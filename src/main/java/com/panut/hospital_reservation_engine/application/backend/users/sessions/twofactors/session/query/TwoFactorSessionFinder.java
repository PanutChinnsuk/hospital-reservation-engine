package com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.query;

import com.panut.hospital_reservation_engine.infrastructure.exception.NotFound;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import com.panut.hospital_reservation_engine.infrastructure.repository.TwoFactorSessionRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class TwoFactorSessionFinder {
    private final TwoFactorSessionRepository twoFactorSessionRepository;


    public TwoFactorSessionFinder(TwoFactorSessionRepository twoFactorSessionRepository) {
        this.twoFactorSessionRepository = twoFactorSessionRepository;
    }



    public TwoFactorSession findForVerification(UUID sessionId) {
        return twoFactorSessionRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new NotFound("Two factor session not found by id."));
    }
}
