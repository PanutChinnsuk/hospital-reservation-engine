package com.panut.hospital_reservation_engine.application.backend.users.role.validator;

import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserRoleType;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRoleRepository;
import org.springframework.stereotype.Component;

@Component
public class UserRoleValidator {
    private final UserRoleRepository userRoleRepository;

    public UserRoleValidator(UserRoleRepository userRoleRepository) {
        this.userRoleRepository = userRoleRepository;
    }


    public void validateUserAlreadyHaveRole(final User user,
                                            final UserRoleType userRoleType) {
        if (userRoleRepository.alreadyExistForUser(
                user.getUserId(), userRoleType.getUserRoleEnum()
        )) {
            throw new BusinessException("User already have this role.");
        }
    }
}
