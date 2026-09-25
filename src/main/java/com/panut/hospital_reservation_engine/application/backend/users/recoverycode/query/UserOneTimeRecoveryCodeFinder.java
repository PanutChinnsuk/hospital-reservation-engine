package com.panut.hospital_reservation_engine.application.backend.users.recoverycode.query;

import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.model.UserOneTimeRecoveryCode;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserOneTimeRecoveryCodeRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.UUID;

@Component
public class UserOneTimeRecoveryCodeFinder {
    private final UserOneTimeRecoveryCodeRepository userOneTimeRecoveryCodeRepository;

    public UserOneTimeRecoveryCodeFinder(UserOneTimeRecoveryCodeRepository userOneTimeRecoveryCodeRepository) {
        this.userOneTimeRecoveryCodeRepository = userOneTimeRecoveryCodeRepository;
    }



    public UserOneTimeRecoveryCode getOneTimeRecoveryCode(final UUID userId) {
        Pageable safe = PageRequest.of(0, 1);

        List<UserOneTimeRecoveryCode> codes = userOneTimeRecoveryCodeRepository
                .findByUserId(userId, safe);

        if (codes.isEmpty()) throw new BusinessException("Invalid code.");

        return codes.getFirst();

    }
}
