package com.panut.hospital_reservation_engine.application.backend.users.sessions.userrefreshtoken.service;

import com.panut.hospital_reservation_engine.application.backend.users.sessions.userrefreshtoken.UserRefreshTokenEntityManager;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserRefreshToken;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import org.springframework.stereotype.Service;

@Service
public class UserRefreshTokenCreateService {
    private final UserRefreshTokenEntityManager userRefreshTokenEntityManager;

    public UserRefreshTokenCreateService(UserRefreshTokenEntityManager userRefreshTokenEntityManager) {
        this.userRefreshTokenEntityManager = userRefreshTokenEntityManager;
    }


    public UserRefreshToken createUserRefreshToken(final UserSession userSession) {
        return userRefreshTokenEntityManager.save(
                UserRefreshToken.builder()
                        .userSession(userSession)
                        .clientAddress(userSession.getClientAddress())
                        .expiresAt(userSession.getExpiresAt())
                        .build()
        );
    }
}
