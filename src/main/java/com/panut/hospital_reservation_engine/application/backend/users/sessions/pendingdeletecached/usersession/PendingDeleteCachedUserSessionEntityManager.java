package com.panut.hospital_reservation_engine.application.backend.users.sessions.pendingdeletecached.usersession;

import com.panut.hospital_reservation_engine.infrastructure.model.PendingDeleteCachedUserSession;
import com.panut.hospital_reservation_engine.infrastructure.repository.PendingDeleteCachedUserSessionRepository;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PendingDeleteCachedUserSessionEntityManager {
    private final PendingDeleteCachedUserSessionRepository pendingDeleteCachedUserSessionRepository;

    public PendingDeleteCachedUserSessionEntityManager(PendingDeleteCachedUserSessionRepository pendingDeleteCachedUserSessionRepository) {
        this.pendingDeleteCachedUserSessionRepository = pendingDeleteCachedUserSessionRepository;
    }

    public PendingDeleteCachedUserSession save(final PendingDeleteCachedUserSession pendingDeleteCachedUserSession) {
        return pendingDeleteCachedUserSessionRepository.save(pendingDeleteCachedUserSession);
    }

    public List<PendingDeleteCachedUserSession> saveAll
            (final List<PendingDeleteCachedUserSession> pendingDeleteCachedUserSessions) {
        return pendingDeleteCachedUserSessionRepository
                .saveAll(pendingDeleteCachedUserSessions);
    }
}
