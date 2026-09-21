package com.panut.hospital_reservation_engine.application.backend.authentication.impl;

import com.panut.hospital_reservation_engine.api.data.authentication.AuthenticationData;
import com.panut.hospital_reservation_engine.application.SpringTransactionSynchronization;
import com.panut.hospital_reservation_engine.application.backend.authentication.service.sessiontokens.AuthenticationSessionService;
import com.panut.hospital_reservation_engine.application.backend.authentication.userloginattempt.internal.InternalUserLoginAttemptCreateService;
import com.panut.hospital_reservation_engine.application.backend.authentication.userloginattempt.validator.UserLoginAttemptValidator;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.TwoFactorRequestService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.query.TwoFactorSessionFinder;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.service.TwoFactorVerificationService;
import com.panut.hospital_reservation_engine.application.backend.users.user.UserFinder;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.exception.InvalidCredential;
import com.panut.hospital_reservation_engine.infrastructure.exception.Unauthorized;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.blacklist.JwtTokenBlacklist;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.claims.JwtClaims;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwt;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
@Slf4j
public class AuthenticationServiceImpl {

    private final AuthenticationSessionService authenticationSessionService;
    private final EncoderService encoderService;
    private final UserFinder userFinder;
    private final UserLoginAttemptValidator userLoginAttemptValidator;
    private final InternalUserLoginAttemptCreateService internalUserLoginAttemptCreateService;
    private final TwoFactorRequestService twoFactorRequestService;
    private final TwoFactorVerificationService twoFactorVerificationService;
    private final JwtClaims jwtClaims;
    private final TwoFactorSessionFinder twoFactorSessionFinder;
    private final JwtTokenBlacklist jwtTokenBlacklist;

    public AuthenticationServiceImpl(EncoderService encoderService,
                                     UserFinder userFinder,
                                     UserLoginAttemptValidator userLoginAttemptValidator,
                                     InternalUserLoginAttemptCreateService internalUserLoginAttemptCreateService,
                                     AuthenticationSessionService authenticationSessionService,
                                     TwoFactorRequestService twoFactorRequestService,
                                     TwoFactorVerificationService twoFactorVerificationService,
                                     JwtClaims jwtClaims,
                                     TwoFactorSessionFinder twoFactorSessionFinder,
                                     JwtTokenBlacklist jwtTokenBlacklist) {


        this.encoderService = encoderService;
        this.userFinder = userFinder;
        this.userLoginAttemptValidator = userLoginAttemptValidator;
        this.internalUserLoginAttemptCreateService = internalUserLoginAttemptCreateService;
        this.authenticationSessionService = authenticationSessionService;
        this.twoFactorRequestService = twoFactorRequestService;
        this.twoFactorVerificationService = twoFactorVerificationService;
        this.jwtClaims = jwtClaims;
        this.twoFactorSessionFinder = twoFactorSessionFinder;
        this.jwtTokenBlacklist = jwtTokenBlacklist;

    }


    public Map<String,String> authenticate(final AuthenticationData data,
                                           final String clientAddress) {


        String username = data.getUsername();
        String password = data.getPassword();

        User user = userFinder.findByUsername(username);
        boolean isPasswordMatched = encoderService.isRawEqualHashed(
                password,
                user.getPasswordHash()
        );

        userLoginAttemptValidator.validateExceededAttempts(user, clientAddress);
        if (!isPasswordMatched) {
            internalUserLoginAttemptCreateService.createUserLoginAttempt(
                    user, clientAddress
            );

            throw new InvalidCredential("Unmatched password.");
        }

        //change to if isVerified later
        if (user.getEmail() != null) {
            return twoFactorRequestService
                    .requestTwoFactorSession(user, clientAddress,
                            TwoFactorTypeEnum.LOGIN_2FA);
        }


        return authenticationSessionService.
                getNon2FASessionToken(user, clientAddress);
    }

    public Map<String,String> verifyLogin2FA(final String twoFactorToken,
                                             final String clientAddress,
                                             final String code) {

        Claims validated = jwtClaims.getValidatedToken(twoFactorToken);
        String jwtIndividualKey = JwtClaims.getIndividualKey(validated);
        jwtTokenBlacklist.checkBlacklist(jwtIndividualKey);


        UUID twoFactorSessionId = JwtClaims.getTokenId(validated);
        TwoFactorTypeEnum twoFactorTypeEnum = JwtClaims.getEnum(validated,
                TwoFactorTypeEnum.class, JwtTokenBuilder.TWO_FACTOR_TYPE_CLAIM);

        TwoFactorSession session = twoFactorSessionFinder
                .findForVerification(twoFactorSessionId);

        try {
            twoFactorVerificationService.verifyTwoFactorSession(session,
                    clientAddress, code, TwoFactorTypeEnum.LOGIN_2FA);
        }catch (Unauthorized e) {
            if (e.isInvalidToken()) {
                jwtTokenBlacklist.blacklist(jwtIndividualKey);
                log.info("Forced blacklisted two factor token for unauthorized.");
            }
            throw e;
        }


        SpringTransactionSynchronization.runAfterTransaction(() ->
                jwtTokenBlacklist.blacklist(jwtIndividualKey));

        return authenticationSessionService.
                getNon2FASessionToken(session.getUser(), clientAddress);
    }
}
