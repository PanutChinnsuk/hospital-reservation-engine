package com.panut.hospital_reservation_engine.application.backend.users.user.validator;

import com.panut.hospital_reservation_engine.api.data.users.registration.UserRegistrationData;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserEmailRepository;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRepository;
import org.springframework.stereotype.Component;

@Component
public class UserRegistrationValidator {
    private final UserRepository userRepository;
    private final UserEmailRepository userEmailRepository;

    public UserRegistrationValidator(UserRepository userRepository, UserEmailRepository userEmailRepository) {
        this.userRepository = userRepository;
        this.userEmailRepository = userEmailRepository;
    }

    public void validateEmail(final String email) {
        if (userEmailRepository.existsByEmail(email)) {
            throw new BusinessException("Email already exist.");
        }
    }

    public void validateUsernameAndEmail(final UserRegistrationData data) {
        String username = data.getUsername();
        String email = data.getEmail();

        if (userRepository.existsByUsername(username)) {
            throw new BusinessException("Username already exist.");
        }
        validateEmail(email);

    }
}
