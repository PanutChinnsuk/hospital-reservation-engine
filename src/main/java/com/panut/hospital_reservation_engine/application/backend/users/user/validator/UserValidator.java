package com.panut.hospital_reservation_engine.application.backend.users.user.validator;

import com.panut.hospital_reservation_engine.core.model.statuslist.user.UserStatusEnum;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.exception.Forbidden;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.user.UserModel;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRepository;
import com.panut.hospital_reservation_engine.infrastructure.repository.querybody.HospitalAlreadyExistField;
import org.springframework.stereotype.Component;

@Component
public class UserValidator {
    private final UserRepository userRepository;

    public UserValidator(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void validateUserStatus(final UserModel user) {
        if (user.getUserStatusEnum() != UserStatusEnum.ACTIVE) {
            throw new BusinessException("User is not active.");
        }



    }


}
