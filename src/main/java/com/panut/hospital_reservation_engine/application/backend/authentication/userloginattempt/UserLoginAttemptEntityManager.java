package com.panut.hospital_reservation_engine.application.backend.authentication.userloginattempt;

import com.panut.hospital_reservation_engine.infrastructure.model.UserLoginAttempt;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserLoginAttemptRepository;
import org.springframework.stereotype.Component;

@Component
public class UserLoginAttemptEntityManager {
    private final UserLoginAttemptRepository userLoginAttemptRepository;

    public UserLoginAttemptEntityManager(UserLoginAttemptRepository userLoginAttemptRepository) {
        this.userLoginAttemptRepository = userLoginAttemptRepository;
    }


    public UserLoginAttempt save(final UserLoginAttempt userLoginAttempt) {
        return this.userLoginAttemptRepository.save(userLoginAttempt);
    }
}
