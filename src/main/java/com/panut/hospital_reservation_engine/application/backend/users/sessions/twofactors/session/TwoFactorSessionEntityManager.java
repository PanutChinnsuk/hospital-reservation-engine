package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session;

import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import com.panut.hospital_reservation_engine.infrastructure.repository.TwoFactorSessionRepository;
import org.springframework.stereotype.Component;

@Component
public class TwoFactorSessionEntityManager {
    private final TwoFactorSessionRepository twoFactorSessionRepository;

    public TwoFactorSessionEntityManager(TwoFactorSessionRepository twoFactorSessionRepository) {
        this.twoFactorSessionRepository = twoFactorSessionRepository;
    }


    public TwoFactorSession save(final TwoFactorSession twoFactorSession) {
        return twoFactorSessionRepository.save(twoFactorSession);
    }
}
