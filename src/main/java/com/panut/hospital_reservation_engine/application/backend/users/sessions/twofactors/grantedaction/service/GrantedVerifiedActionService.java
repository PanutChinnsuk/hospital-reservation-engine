package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.grantedaction.service;

import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.grantedaction.GrantedVerifiedActionEntityManager;
import com.panut.hospital_reservation_engine.application.property.GrantedVerifiedActionProperty;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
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
import java.util.UUID;

@Service
@Slf4j
public class GrantedVerifiedActionService {
    private final GrantedVerifiedActionEntityManager grantedVerifiedActionEntityManager;
    private final GrantedVerifiedActionRepository grantedVerifiedActionRepository;
    private final GrantedVerifiedActionProperty property;
    private final JwtClaims jwtClaims;

    public GrantedVerifiedActionService(GrantedVerifiedActionEntityManager grantedVerifiedActionEntityManager,
                                        GrantedVerifiedActionRepository grantedVerifiedActionRepository,
                                        GrantedVerifiedActionProperty grantedVerifiedActionProperty,
                                        JwtClaims jwtClaims) {
        this.grantedVerifiedActionEntityManager = grantedVerifiedActionEntityManager;
        this.grantedVerifiedActionRepository = grantedVerifiedActionRepository;
        this.property = grantedVerifiedActionProperty;
        this.jwtClaims = jwtClaims;
    }

    private void lockAndRevoke(final UUID userId,
                               final TwoFactorTypeEnum action) {
        grantedVerifiedActionRepository
                .clearGrantedVerifiedActions(
                        grantedVerifiedActionRepository
                                .findForRevoke(userId,
                                        action,
                                        LocalDateTime.now())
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
    private void consume(@Nullable UUID userId,
                              TwoFactorTypeEnum action,
                              String twoFactorToken) {
        Claims validated = jwtClaims.getValidatedToken(twoFactorToken);
        UUID jwtIndividualKey = JwtClaims.getIndividualKeyAsUUID(validated);

        UUID currentUserId = CurrentUser.getCurrentUserId(userId);

        GrantedVerifiedAction granted = grantedVerifiedActionRepository
                .findForConsume(currentUserId, action, LocalDateTime.now(),
                        jwtIndividualKey).orElseThrow(() ->
                        new BusinessException("user does not have" +
                                " granted action for " + action.name()));


        lockAndRevoke(userId, action);
        log.info(String.format("Consumed granted verified action. current revoke: %s")
                ,granted.getRevoked());
    }

    public void consumeGrantedAction(final TwoFactorTypeEnum twoFactorTypeEnum,
                                     String twoFactorToken) {
        consume(null, twoFactorTypeEnum, twoFactorToken);
    }

    public void consumeGrantedAction(final UUID userId,
                                     final TwoFactorTypeEnum twoFactorTypeEnum,
                                     String twoFactorToken) {
        consume(userId, twoFactorTypeEnum, twoFactorToken);
    }
}
