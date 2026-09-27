package com.panut.hospital_reservation_engine.application.backend.authentication.impl;

import com.panut.hospital_reservation_engine.api.data.authentication.AuthenticationData;
import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorVerificationData;
import com.panut.hospital_reservation_engine.api.data.authentication.UserOneTimeRecoveryCodeData;
import com.panut.hospital_reservation_engine.api.data.authentication.UserOneTimeRecoveryCodeVerificationData;
import com.panut.hospital_reservation_engine.application.SpringTransactionSynchronization;
import com.panut.hospital_reservation_engine.application.backend.authentication.service.sessiontokens.AuthenticationSessionService;
import com.panut.hospital_reservation_engine.application.backend.authentication.userloginattempt.internal.InternalUserLoginAttemptCreateService;
import com.panut.hospital_reservation_engine.application.backend.authentication.userloginattempt.validator.UserLoginAttemptValidator;
import com.panut.hospital_reservation_engine.application.backend.users.recoverycode.service.UserOneTimeRecoveryCodeService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.TwoFactorRequestService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.query.TwoFactorSessionFinder;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.service.TwoFactorVerificationService;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.exception.InvalidCredential;
import com.panut.hospital_reservation_engine.infrastructure.exception.Unauthorized;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.blacklist.JwtTokenBlacklist;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.claims.JwtClaims;
import io.jsonwebtoken.Claims;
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
    private final UserOneTimeRecoveryCodeService userOneTimeRecoveryCodeService;


    public AuthenticationServiceImpl(EncoderService encoderService,
                                     UserFinder userFinder,
                                     UserLoginAttemptValidator userLoginAttemptValidator,
                                     InternalUserLoginAttemptCreateService internalUserLoginAttemptCreateService,
                                     AuthenticationSessionService authenticationSessionService,
                                     TwoFactorRequestService twoFactorRequestService,
                                     TwoFactorVerificationService twoFactorVerificationService,
                                     UserOneTimeRecoveryCodeService userOneTimeRecoveryCodeService) {


        this.encoderService = encoderService;
        this.userFinder = userFinder;
        this.userLoginAttemptValidator = userLoginAttemptValidator;
        this.internalUserLoginAttemptCreateService = internalUserLoginAttemptCreateService;
        this.authenticationSessionService = authenticationSessionService;
        this.twoFactorRequestService = twoFactorRequestService;
        this.twoFactorVerificationService = twoFactorVerificationService;
        this.userOneTimeRecoveryCodeService = userOneTimeRecoveryCodeService;

    }


    public Map<String,String> authenticate(final AuthenticationData data,
                                           final String clientAddress) {

        String username = data.getUsername();
        String password = data.getPassword();

        User user = userFinder.findByUsernameForAuthentication(username);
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


        if (user.getUserEmail().getVerified()) {
            return twoFactorRequestService
                    .requestTwoFactorSession(user, clientAddress,
                            TwoFactorTypeEnum.LOGIN_2FA);
        }


        return authenticationSessionService.
                getAuthenticationTokens(user, clientAddress);
    }

    @OverloadHelper
    private TwoFactorSession handleTwoFactorLogin(final TwoFactorVerificationData data) {
        //skip the check if two factor session belongs to current
        //user session, due to having no session
        String userSessionJwt = null;

        TwoFactorSession session = twoFactorVerificationService
                .verifyFromRequest(data, TwoFactorTypeEnum.LOGIN_2FA,
                        userSessionJwt);

        return session;
    }

    public Map<String,String> verifyLogin2FA(final TwoFactorVerificationData data) {
        TwoFactorSession session =  handleTwoFactorLogin(data);

        return authenticationSessionService.
                getAuthenticationTokens(session.getUser(), data.getClientAddress());
    }

    public Map<String,String> useRecoveryCode(final UserOneTimeRecoveryCodeVerificationData data,
                                              final UserOneTimeRecoveryCodeData recoveryData) {
        TwoFactorSession session = handleTwoFactorLogin(data);
        userOneTimeRecoveryCodeService
                .consume(session.getUser().getUserId(), recoveryData);

        return authenticationSessionService.
                getAuthenticationTokens(session.getUser(), data.getClientAddress());
    }
}
