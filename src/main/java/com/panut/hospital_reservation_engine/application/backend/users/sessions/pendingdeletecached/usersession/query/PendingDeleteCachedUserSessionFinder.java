package com.panut.hospital_reservation_engine.application.backend.users.sessions.pendingdeletecached.usersession.query;

import com.panut.hospital_reservation_engine.infrastructure.hibernate.property.HibernateProperty;
import com.panut.hospital_reservation_engine.infrastructure.repository.PendingDeleteCachedUserSessionRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Component
public class PendingDeleteCachedUserSessionFinder {
    private final PendingDeleteCachedUserSessionRepository pendingDeleteCachedUserSessionRepository;
    private final HibernateProperty hibernateProperty;

    public PendingDeleteCachedUserSessionFinder(PendingDeleteCachedUserSessionRepository pendingDeleteCachedUserSessionRepository,
                                                HibernateProperty hibernateProperty) {
        this.pendingDeleteCachedUserSessionRepository = pendingDeleteCachedUserSessionRepository;
        this.hibernateProperty = hibernateProperty;
    }

    public List<UUID> getPendings() {
        return pendingDeleteCachedUserSessionRepository
                .getPendings(LocalDateTime.now(),
                        PageRequest.of(0, hibernateProperty.getBatchSize()));

    }
}
