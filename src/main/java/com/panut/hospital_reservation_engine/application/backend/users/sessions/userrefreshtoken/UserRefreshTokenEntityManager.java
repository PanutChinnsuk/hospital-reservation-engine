package com.panut.hospital_reservation_engine.application.backend.users.sessions.userrefreshtoken;

import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserRefreshToken;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRefreshTokenRepository;
import org.springframework.stereotype.Component;

@Component
public class UserRefreshTokenEntityManager {
    private final UserRefreshTokenRepository userRefreshTokenRepository;

    public UserRefreshTokenEntityManager(UserRefreshTokenRepository userRefreshTokenRepository) {
        this.userRefreshTokenRepository = userRefreshTokenRepository;
    }

    public UserRefreshToken save(final UserRefreshToken userRefreshToken) {
        return userRefreshTokenRepository.save(userRefreshToken);
    }
}
