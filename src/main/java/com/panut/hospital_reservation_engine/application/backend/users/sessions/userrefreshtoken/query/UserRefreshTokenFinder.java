package com.panut.hospital_reservation_engine.application.backend.users.sessions.userrefreshtoken.query;

import com.panut.hospital_reservation_engine.infrastructure.exception.NotFound;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserRefreshToken;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRefreshTokenRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UserRefreshTokenFinder {
    private final UserRefreshTokenRepository userRefreshTokenRepository;

    public UserRefreshTokenFinder(UserRefreshTokenRepository userRefreshTokenRepository) {
        this.userRefreshTokenRepository = userRefreshTokenRepository;
    }


    public UserRefreshToken getForValidation(final UUID refreshTokenId) {
        return userRefreshTokenRepository.getForValidation(refreshTokenId)
                .orElseThrow(() -> new NotFound("User refesh token not found by id."));
    }

}
