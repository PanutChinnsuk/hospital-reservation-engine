package com.panut.hospital_reservation_engine.application.backend.users.sessions.usersession.query;

import com.panut.hospital_reservation_engine.application.property.UserSessionProperty;
import com.panut.hospital_reservation_engine.infrastructure.exception.NotFound;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserSessionRepository;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Component
public class UserSessionFinder {
    private final UserSessionRepository userSessionRepository;
    private final UserSessionProperty userSessionProperty;

    public UserSessionFinder(UserSessionRepository userSessionRepository,
                             UserSessionProperty userSessionProperty) {
        this.userSessionRepository = userSessionRepository;
        this.userSessionProperty = userSessionProperty;
    }



    public UserSession getForValidation(final UUID sessionId) {
        return userSessionRepository.findForValidation(sessionId)
                .orElseThrow(() -> new NotFound("User session not found" +
                        " by id for validation."));


    }

    public UserSession findById(final UUID sessionId) {
        return userSessionRepository.findBySessionId(sessionId)
                .orElseThrow(() -> new NotFound("User session not found" +
                        " by id."));
    }

    public List<UserSession> findAllNonExpiredByUserIdForRevoke(final UUID userId) {
        List<UserSession> userSessions = userSessionRepository
                .findAllByUserId(userId, LocalDateTime.now(),
                        PageRequest.of(0, userSessionProperty.getBatchRevokeLimit()));

        if (userSessions.size() <= 0) {
            throw new NotFound("No valid user sessions to revoke.");
        }

        return userSessions;
    }
}
