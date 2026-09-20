package com.panut.hospital_reservation_engine.application.backend.users.sessions.usersession;

import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserSessionRepository;
import org.springframework.stereotype.Component;

@Component
public class UserSessionEntityManager {
    private final UserSessionRepository userSessionRepository;

    public UserSessionEntityManager(UserSessionRepository userSessionRepository) {
        this.userSessionRepository = userSessionRepository;
    }

    public UserSession save(final UserSession userSession) {
        return userSessionRepository.save(userSession);
    }
}
