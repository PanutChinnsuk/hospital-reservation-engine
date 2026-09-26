package com.panut.hospital_reservation_engine.application.backend.users.role.service;

import com.panut.hospital_reservation_engine.application.backend.users.role.UserRoleTypeEntityManager;
import com.panut.hospital_reservation_engine.application.backend.users.role.validator.UserRoleTypeValidator;
import com.panut.hospital_reservation_engine.core.model.rolelist.user.UserRoleEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.UserRoleType;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserRoleTypeCreateService {
    private final UserRoleTypeValidator userRoleTypeValidator;
    private final UserRoleTypeEntityManager userRoleTypeEntityManager;

    public UserRoleTypeCreateService(UserRoleTypeValidator userRoleTypeValidator,
                                     UserRoleTypeEntityManager userRoleTypeEntityManager) {
        this.userRoleTypeValidator = userRoleTypeValidator;
        this.userRoleTypeEntityManager = userRoleTypeEntityManager;
    }




    public UserRoleType createUserRoleType(final UserRoleEnum userRoleEnum) {
        userRoleTypeValidator.validateDuplicates(userRoleEnum);

        UserRoleType userRoleType = userRoleTypeEntityManager.save(
                UserRoleType.builder()
                        .userRoleEnum(userRoleEnum)
                        .build()
        );


        log.info("Created user role type.");
        return userRoleType;
    }
}
