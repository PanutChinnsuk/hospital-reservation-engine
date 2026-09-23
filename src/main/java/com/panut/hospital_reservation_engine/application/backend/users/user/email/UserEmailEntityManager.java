package com.panut.hospital_reservation_engine.application.backend.users.user.email;

import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserEmailRepository;
import org.springframework.stereotype.Component;

@Component
public class UserEmailEntityManager {
    private final UserEmailRepository userEmailRepository;

    public UserEmailEntityManager(UserEmailRepository userEmailRepository) {
        this.userEmailRepository = userEmailRepository;
    }

    public UserEmail save(final UserEmail userEmail) {
        return userEmailRepository.save(userEmail);
    }
}
