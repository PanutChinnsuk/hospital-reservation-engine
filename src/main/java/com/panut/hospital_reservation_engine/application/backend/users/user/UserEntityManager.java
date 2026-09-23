package com.panut.hospital_reservation_engine.application.backend.users.user;

import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class UserEntityManager {
    private final UserRepository userRepository;

    public UserEntityManager(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User save(final User user) {
        return this.userRepository.save(user);
    }
}
