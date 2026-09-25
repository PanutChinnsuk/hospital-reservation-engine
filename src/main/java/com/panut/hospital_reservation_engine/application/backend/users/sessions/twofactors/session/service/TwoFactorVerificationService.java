package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.service;

import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorVerificationData;
import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.application.SpringTransactionSynchronization;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.grantedaction.service.GrantedVerifiedActionService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.query.TwoFactorSessionFinder;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.validator.TwoFactorSessionValidator;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.validator.AuthenticationSessionValidator;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.exception.Unauthorized;
import com.panut.hospital_reservation_engine.infrastructure.model.GrantedVerifiedAction;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import com.panut.hospital_reservation_engine.infrastructure.model.user.UserModel;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.blacklist.JwtTokenBlacklist;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.claims.JwtClaims;
import io.jsonwebtoken.Claims;
import jakarta.annotation.Nullable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class TwoFactorVerificationService {
    private final AuthenticationSessionValidator authenticationSessionValidator;
    private final TwoFactorSessionValidator twoFactorSessionValidator;
    private final JwtTokenBlacklist jwtTokenBlacklist;
    private final JwtClaims jwtClaims;
    private final TwoFactorSessionFinder twoFactorSessionFinder;
    private final GrantedVerifiedActionService grantedVerifiedActionService;

    public TwoFactorVerificationService(AuthenticationSessionValidator authenticationSessionValidator,
                                        TwoFactorSessionValidator twoFactorSessionValidator,
                                        JwtTokenBlacklist jwtTokenBlacklist,
                                        JwtClaims jwtClaims,
                                        TwoFactorSessionFinder twoFactorSessionFinder,
                                        GrantedVerifiedActionService grantedVerifiedActionService) {
        this.authenticationSessionValidator = authenticationSessionValidator;
        this.twoFactorSessionValidator = twoFactorSessionValidator;
        this.jwtTokenBlacklist = jwtTokenBlacklist;
        this.jwtClaims = jwtClaims;
        this.twoFactorSessionFinder = twoFactorSessionFinder;
        this.grantedVerifiedActionService = grantedVerifiedActionService;
    }

    private final long EXPECTED_VERSION = 0L;

    public void verifyTwoFactorSession(TwoFactorSession twoFactorSession,
                                       String clientAddress,
                                       @Nullable String code,
                                       TwoFactorTypeEnum fromIdentifier,
                                       TwoFactorTypeEnum requiredTwoFactorType,
                                       UUID userSessionJwtIndividualKey) {
        twoFactorSessionValidator.validateBelongToUserSession(twoFactorSession,
                userSessionJwtIndividualKey);

        UUID currentUserId = CurrentUser.isNotAuthenticated()
                ? twoFactorSession.getUser().getUserId()
                : CurrentUser.getCurrentUser().getUserId();

        authenticationSessionValidator
                .validateAuthenticationSession(twoFactorSession,
                        currentUserId,
                        EXPECTED_VERSION,
                        clientAddress);
        twoFactorSessionValidator.validateSameType(fromIdentifier, twoFactorSession,
                requiredTwoFactorType);

        if (code != null) twoFactorSessionValidator.validateCode(code, twoFactorSession);

    }

    private UUID getUserSessionJwtIndividualKey(String userSessionJwt) {
        if (userSessionJwt == null) return UUID.randomUUID();

        Claims validated = jwtClaims.getValidatedToken(userSessionJwt);

        return JwtClaims.getIndividualKeyAsUUID(validated);
    }


    public TwoFactorSession verifyFromRequest(TwoFactorVerificationData data,
                                              TwoFactorTypeEnum requiredTwoFactorType,
                                              String userSessionJwt) {
        Claims validated = jwtClaims.getValidatedToken(data.getTwoFactorToken());
        String jwtIndividualKey = JwtClaims.getIndividualKey(validated);
        jwtTokenBlacklist.checkBlacklist(jwtIndividualKey);
        UUID userSessionJwtIndividualKey = getUserSessionJwtIndividualKey(userSessionJwt);


        UUID twoFactorSessionId = JwtClaims.getTokenId(validated);
        TwoFactorTypeEnum fromIdentifier = JwtClaims.getEnum(validated,
                TwoFactorTypeEnum.class, JwtTokenBuilder.TWO_FACTOR_TYPE_CLAIM);

        TwoFactorSession session = twoFactorSessionFinder
                .findForVerification(twoFactorSessionId);


        try {
            verifyTwoFactorSession(session,
                    data.getClientAddress(), data.getCode(), fromIdentifier,
                    requiredTwoFactorType, userSessionJwtIndividualKey);
        }catch (Unauthorized e) {
            if (e.isInvalidToken()) {
                jwtTokenBlacklist.blacklist(jwtIndividualKey);
                log.info("Forced blacklisted two factor token for unauthorized.");
            }
            throw e;
        }

        session.revoke();
        session.setParsedToken(validated);

        SpringTransactionSynchronization.runAfterTransaction(() ->
                jwtTokenBlacklist.blacklist(jwtIndividualKey));
        return session;

    }


    public GrantedVerifiedAction verifyAndGrant(TwoFactorVerificationData data,
                                                TwoFactorTypeEnum requiredTwoFactorType,
                                                String userSessionJwt) {
        TwoFactorSession session = verifyFromRequest(data, requiredTwoFactorType,
                userSessionJwt);
        UUID jwtIndividualKey = JwtClaims.getIndividualKeyAsUUID(session.getParsedToken());
        GrantedVerifiedAction action =
                grantedVerifiedActionService.grantAction(session.getUser(),
                        session.getTwoFactorCode().getTwoFactorTypeEnum(),
                        jwtIndividualKey);



        return action;

    }
}
