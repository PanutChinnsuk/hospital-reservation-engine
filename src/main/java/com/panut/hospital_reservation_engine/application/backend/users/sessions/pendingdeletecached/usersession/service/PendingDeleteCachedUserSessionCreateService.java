package com.panut.hospital_reservation_engine.application.backend.users.sessions.pendingdeletecached.usersession.service;

import com.panut.hospital_reservation_engine.application.backend.users.sessions.pendingdeletecached.usersession.PendingDeleteCachedUserSessionEntityManager;
import com.panut.hospital_reservation_engine.application.property.UserSessionProperty;
import com.panut.hospital_reservation_engine.infrastructure.model.PendingDeleteCachedUserSession;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class PendingDeleteCachedUserSessionCreateService {
    private final PendingDeleteCachedUserSessionEntityManager pendingDeleteCachedUserSessionEntityManager;
    private final UserSessionProperty userSessionProperty;

    public PendingDeleteCachedUserSessionCreateService(PendingDeleteCachedUserSessionEntityManager pendingDeleteCachedUserSessionEntityManager,
                                                       UserSessionProperty userSessionProperty) {
        this.pendingDeleteCachedUserSessionEntityManager = pendingDeleteCachedUserSessionEntityManager;
        this.userSessionProperty = userSessionProperty;
    }



    private PendingDeleteCachedUserSession build(final UUID sessionId) {


        return PendingDeleteCachedUserSession.builder()
                .cachedSessionId(sessionId)
                .pendingExpiresAt(
                        userSessionProperty.getPendingDeleteCachedUserSessionExpiry()
                ).build();
    }




    @Transactional(propagation = Propagation.MANDATORY)
    public List<PendingDeleteCachedUserSession> safeAddPending(List<UserSession> userSessions) {
        return pendingDeleteCachedUserSessionEntityManager.saveAll(
                userSessions.stream().map(us -> build(us.getSessionId())).toList()
        );
    }

    @Transactional(propagation = Propagation.MANDATORY)
    public PendingDeleteCachedUserSession safeAddPending(UserSession userSession) {
        return pendingDeleteCachedUserSessionEntityManager.save(build(userSession
                .getSessionId()));
    }

    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public PendingDeleteCachedUserSession forcedAddPending(UUID sessionId) {
        return pendingDeleteCachedUserSessionEntityManager
                .save(build(sessionId));
    }

}
