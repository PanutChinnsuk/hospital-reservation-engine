package com.panut.hospital_reservation_engine.application.backend.authentication.impl;

import com.panut.hospital_reservation_engine.application.backend.authentication.service.sessiontokens.AuthenticationSessionService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.userrefreshtoken.query.UserRefreshTokenFinder;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.validator.AuthenticationSessionValidator;
import com.panut.hospital_reservation_engine.application.property.UserSessionProperty;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserRefreshToken;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.claims.JwtClaims;
import io.jsonwebtoken.Claims;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
public class AuthenticatedSessionRefreshServiceImpl {
    private final AuthenticationSessionValidator authenticationSessionValidator;
    private final AuthenticationSessionService authenticationSessionService;
    private final UserRefreshTokenFinder userRefreshTokenFinder;
    private final JwtClaims jwtClaims;
    private final UserSessionProperty userSessionProperty;


    public AuthenticatedSessionRefreshServiceImpl(AuthenticationSessionValidator authenticationSessionValidator,
                                                  AuthenticationSessionService authenticationSessionService,
                                                  UserRefreshTokenFinder userRefreshTokenFinder,
                                                  JwtClaims jwtClaims,
                                                  UserSessionProperty userSessionProperty) {
        this.authenticationSessionValidator = authenticationSessionValidator;
        this.authenticationSessionService = authenticationSessionService;
        this.userRefreshTokenFinder = userRefreshTokenFinder;
        this.jwtClaims = jwtClaims;
        this.userSessionProperty = userSessionProperty;
    }



    public Map<String, String> refresh(final String refreshTokenJwt,
                                       final String currentUserSessionTokenJwt,
                                       final String clientAddress) {
        Claims validatedRefreshToken = jwtClaims.getValidatedToken(refreshTokenJwt);
        Claims validatedUserSessionToken = jwtClaims
                .getValidatedToken(currentUserSessionTokenJwt);

        UUID refreshTokenId = JwtClaims.getTokenId(validatedRefreshToken);
        UserRefreshToken userRefreshToken = userRefreshTokenFinder
                .getForValidation(refreshTokenId);


        authenticationSessionValidator.validateMatchedUserSessionIdentifier(
                JwtClaims.getTokenId(validatedUserSessionToken),
                userRefreshToken
        );
        authenticationSessionValidator.validateAuthenticationSession(userRefreshToken,
                clientAddress);

        userRefreshToken.revoke();
        userRefreshToken.getSession().replaceExpiry(userSessionProperty.getExpiry());

        return authenticationSessionService.refresh(userRefreshToken);
    }
}
