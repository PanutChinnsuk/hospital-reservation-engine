package com.panut.hospital_reservation_engine.application.backend.authentication.userloginattempt.internal;

import com.panut.hospital_reservation_engine.application.backend.authentication.userloginattempt.UserLoginAttemptEntityManager;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserLoginAttempt;
import org.springframework.stereotype.Service;

@Service
public class InternalUserLoginAttemptCreateService {
    private final UserLoginAttemptEntityManager userLoginAttemptEntityManager;

    public InternalUserLoginAttemptCreateService(UserLoginAttemptEntityManager userLoginAttemptEntityManager) {
        this.userLoginAttemptEntityManager = userLoginAttemptEntityManager;
    }


    public void createUserLoginAttempt(final User user,
                                       final String clientAddress) {
        userLoginAttemptEntityManager.save(
                UserLoginAttempt.builder()
                        .user(user)
                        .clientAddress(clientAddress)
                        .build()
        );
    }
}
