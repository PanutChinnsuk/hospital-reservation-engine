package com.panut.hospital_reservation_engine.application.backend.users.user.email.service;

import com.panut.hospital_reservation_engine.application.backend.users.user.email.UserEmailEntityManager;
import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserEmailCreateService {
    private final UserEmailEntityManager userEmailEntityManager;

    public UserEmailCreateService(UserEmailEntityManager userEmailEntityManager) {
        this.userEmailEntityManager = userEmailEntityManager;
    }


    public UserEmail createUserEmail(final String email) {
        UserEmail userEmail = userEmailEntityManager
                .save(UserEmail.builder().email(email)
                        .build());

        log.info("Created user email.");
        return userEmail;
    }
}
