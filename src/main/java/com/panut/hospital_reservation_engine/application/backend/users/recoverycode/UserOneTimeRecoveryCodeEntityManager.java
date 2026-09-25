package com.panut.hospital_reservation_engine.application.backend.users.recoverycode;

import com.panut.hospital_reservation_engine.infrastructure.model.UserOneTimeRecoveryCode;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserOneTimeRecoveryCodeRepository;
import org.springframework.stereotype.Component;

@Component
public class UserOneTimeRecoveryCodeEntityManager {
    private final UserOneTimeRecoveryCodeRepository userOneTimeRecoveryCodeRepository;

    public UserOneTimeRecoveryCodeEntityManager(UserOneTimeRecoveryCodeRepository userOneTimeRecoveryCodeRepository) {
        this.userOneTimeRecoveryCodeRepository = userOneTimeRecoveryCodeRepository;
    }

    public UserOneTimeRecoveryCode save(final UserOneTimeRecoveryCode userOneTimeRecoveryCode) {
        return userOneTimeRecoveryCodeRepository.save(userOneTimeRecoveryCode);
    }
}
