package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.grantedaction.service;

import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.grantedaction.GrantedVerifiedActionEntityManager;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.application.property.GrantedVerifiedActionProperty;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.UseCurrentUserIdIfProvidedUserIdIsNull;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.model.GrantedVerifiedAction;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.repository.GrantedVerifiedActionRepository;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.claims.JwtClaims;
import io.jsonwebtoken.Claims;
import jakarta.annotation.Nullable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

@Service
@Slf4j
public class GrantedVerifiedActionService {
    private final GrantedVerifiedActionEntityManager grantedVerifiedActionEntityManager;
    private final GrantedVerifiedActionRepository grantedVerifiedActionRepository;
    private final GrantedVerifiedActionProperty property;
    private final JwtClaims jwtClaims;
    private final UserFinder userFinder;

    public GrantedVerifiedActionService(GrantedVerifiedActionEntityManager grantedVerifiedActionEntityManager,
                                        GrantedVerifiedActionRepository grantedVerifiedActionRepository,
                                        GrantedVerifiedActionProperty grantedVerifiedActionProperty,
                                        JwtClaims jwtClaims,
                                        UserFinder userFinder) {
        this.grantedVerifiedActionEntityManager = grantedVerifiedActionEntityManager;
        this.grantedVerifiedActionRepository = grantedVerifiedActionRepository;
        this.property = grantedVerifiedActionProperty;
        this.jwtClaims = jwtClaims;
        this.userFinder = userFinder;
    }

    private void lockAllAndRevoke(final UUID userId,
                               final TwoFactorTypeEnum action) {


        List<Long> ids = grantedVerifiedActionRepository
                .findForRevoke(userId,
                        action,
                        LocalDateTime.now());



        grantedVerifiedActionRepository
                .clearGrantedVerifiedActions(
                        ids
                );

        log.info("Revoke all granted verified actions from user. (Specific action)");
    }


    public GrantedVerifiedAction grantAction(final User user,
                            final TwoFactorTypeEnum action,
                            final UUID jwtIndividualKey) {
        GrantedVerifiedAction granted = grantedVerifiedActionEntityManager.save(
                GrantedVerifiedAction.builder()
                        .user(user)
                        .jwtIndividualKey(jwtIndividualKey)
                        .action(action)
                        .expiresAt(property.getExpiry())
                        .build()
        );

        log.info("Created granted verified action.");

        return granted;
    }


    @OverloadHelper
    private void consumeGrantedAction(@Nullable UUID userId,
                              TwoFactorTypeEnum action,
                              String twoFactorToken) {
        Claims validated = jwtClaims.getValidatedToken(twoFactorToken);
        UUID jwtIndividualKey = JwtClaims.getIndividualKeyAsUUID(validated);

        UUID currentUserId = CurrentUser.getCurrentUserId(userId);

        GrantedVerifiedAction granted = grantedVerifiedActionRepository
                .findForConsume(currentUserId, action, LocalDateTime.now(),
                        jwtIndividualKey).orElseThrow(() ->
                        new BusinessException(String.format(
                                "user does not have" +
                                        " granted action for %s", action.name()
                        )));


        lockAllAndRevoke(userId, action);
        log.info(String.format("Consumed granted verified action. current revoke: %s",
                granted.getRevoked()));
    }


    @OverloadHelper
    private User ifUserEmailIsVerified(final User user,
                                       final TwoFactorTypeEnum required,
                                       final String twoFactorToken) {
        if (user.isEmailVerified()) {
            consumeGrantedAction(user.getUserId(),
                    required, twoFactorToken);
        }

        return user;
    }



    public User consumeIfUserHasVerifiedEmail(final UUID userId,
                                          final TwoFactorTypeEnum required,
                                final String twoFactorToken) {
        UUID currentUserId = CurrentUser.getCurrentUserId(userId);
        User user = userFinder.findForTwoFactor(currentUserId);


        return ifUserEmailIsVerified(user, required, twoFactorToken);

    }

    public User consumeIfUserHasVerifiedEmail(final User user,
                                              final TwoFactorTypeEnum required,
                                              final String twoFactorToken) {
        return ifUserEmailIsVerified(user, required, twoFactorToken);
    }
}
