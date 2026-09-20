package com.panut.hospital_reservation_engine.application.backend.users.sessions.usersession.service;

import com.panut.hospital_reservation_engine.application.backend.users.sessions.usersession.UserSessionEntityManager;
import com.panut.hospital_reservation_engine.application.property.UserSessionProperty;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import org.springframework.stereotype.Service;

@Service
public class UserSessionCreateService {
    private final UserSessionEntityManager userSessionEntityManager;
    private final UserSessionProperty userSessionProperty;

    public UserSessionCreateService(UserSessionEntityManager userSessionEntityManager,
                                    UserSessionProperty userSessionProperty) {
        this.userSessionEntityManager = userSessionEntityManager;
        this.userSessionProperty = userSessionProperty;
    }


    public UserSession createUserSession(final User user,
                                         final String clientAddress) {

        return userSessionEntityManager.save(
                UserSession.builder()
                        .user(user)
                        .clientAddress(clientAddress)
                        .expiresAt(userSessionProperty.getExpiry())
                        .build()
        );
    }
}
