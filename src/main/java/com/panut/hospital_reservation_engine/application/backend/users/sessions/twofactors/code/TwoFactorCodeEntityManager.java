package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.code;

import com.panut.hospital_reservation_engine.infrastructure.model.TwoFactorCode;
import com.panut.hospital_reservation_engine.infrastructure.repository.TwoFactorCodeRepository;
import org.springframework.stereotype.Component;

@Component
public class TwoFactorCodeEntityManager {
    private final TwoFactorCodeRepository twoFactorCodeRepository;

    public TwoFactorCodeEntityManager(TwoFactorCodeRepository twoFactorCodeRepository) {
        this.twoFactorCodeRepository = twoFactorCodeRepository;
    }


    public TwoFactorCode save(final TwoFactorCode twoFactorCode) {
        return twoFactorCodeRepository.save(twoFactorCode);
    }
}
