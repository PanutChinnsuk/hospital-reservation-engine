package com.panut.hospital_reservation_engine.application.backend.authentication.service;

import com.panut.hospital_reservation_engine.api.data.authentication.AuthenticationData;
import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorData;
import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorRequest;
import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorVerificationData;
import com.panut.hospital_reservation_engine.api.data.users.sessions.usersession.UserAllSessionsRevokeData;
import com.panut.hospital_reservation_engine.api.data.users.sessions.usersession.UserSessionRevokeData;
import com.panut.hospital_reservation_engine.api.response.DataResult;
import com.panut.hospital_reservation_engine.application.backend.authentication.impl.AuthenticatedSessionRefreshServiceImpl;
import com.panut.hospital_reservation_engine.application.backend.authentication.impl.AuthenticationServiceImpl;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.TwoFactorRequestService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.usersession.impl.UserSessionRevokeServiceImpl;
import com.panut.hospital_reservation_engine.infrastructure.exception.Forbidden;
import com.panut.hospital_reservation_engine.infrastructure.exception.InvalidCredential;
import com.panut.hospital_reservation_engine.infrastructure.exception.NotFound;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class AuthServ {
    private final AuthenticationServiceImpl authenticationService;
    private final AuthenticatedSessionRefreshServiceImpl authenticatedSessionRefreshService;
    private final UserSessionRevokeServiceImpl userSessionRevokeService;
    private final TwoFactorRequestService twoFactorRequestService;

    public AuthServ(AuthenticationServiceImpl authenticationService,
                    AuthenticatedSessionRefreshServiceImpl authenticatedSessionRefreshService,
                    UserSessionRevokeServiceImpl userSessionRevokeService,
                    TwoFactorRequestService twoFactorRequestService) {
        this.authenticationService = authenticationService;
        this.authenticatedSessionRefreshService = authenticatedSessionRefreshService;
        this.userSessionRevokeService = userSessionRevokeService;
        this.twoFactorRequestService = twoFactorRequestService;
    }

    public DataResult doSOMETHING(final AuthenticationData data,
                                  final String clientAddress) {


        try {
            return new DataResult(authenticationService.authenticate(data,
                    clientAddress),
                    "Successfully authenticated username and password.");
        }catch (NotFound | InvalidCredential e) {

            return DataResult.defaultValue("Incorrect username or password");
        }

    }

    public DataResult ass(String refreshJwt,
                          String currentUserAccessJwt,
                          String clientAddress) {
        return new DataResult(
                authenticatedSessionRefreshService.refresh(refreshJwt, currentUserAccessJwt,
                        clientAddress),
                "bitch"
        );
    }

    public DataResult revokeBatch(UserAllSessionsRevokeData data) {
        userSessionRevokeService.revokeAllSessions(data.getUserId());

        return DataResult.defaultValue("why");
    }

    public DataResult revokeOne(UserSessionRevokeData data) {
        userSessionRevokeService.revokeSession(data.getSessionId());

        return DataResult.defaultValue("why");
    }

    public DataResult verify2FA(TwoFactorVerificationData data) {


        return new DataResult(authenticationService.verifyLogin2FA(data),
                "Successfully verify login via 2fa.");
    }

    public DataResult verify2FA(TwoFactorRequest twoFactorRequest) {


        return new DataResult(twoFactorRequestService,
                "Successfully verify login via 2fa.");
    }
}
