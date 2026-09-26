package com.panut.hospital_reservation_engine.application.backend.users.role.validator;

import com.panut.hospital_reservation_engine.core.model.rolelist.user.UserRoleEnum;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRoleTypeRepository;
import org.springframework.stereotype.Component;

@Component
public class UserRoleTypeValidator {
    private final UserRoleTypeRepository userRoleTypeRepository;


    public UserRoleTypeValidator(UserRoleTypeRepository userRoleTypeRepository) {
        this.userRoleTypeRepository = userRoleTypeRepository;
    }



    public void validateDuplicates(final UserRoleEnum userRoleEnum) {
        if (userRoleTypeRepository.existsByUserRoleEnum(userRoleEnum)) {
            throw new BusinessException("User role enum already exist in" +
                    " the database.");
        }
    }
}
