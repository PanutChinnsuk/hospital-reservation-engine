package com.panut.hospital_reservation_engine.application.backend.users.role.query;

import com.panut.hospital_reservation_engine.core.model.rolelist.user.UserRoleEnum;
import com.panut.hospital_reservation_engine.infrastructure.exception.NotFound;
import com.panut.hospital_reservation_engine.infrastructure.model.UserRoleType;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRoleTypeRepository;
import org.springframework.stereotype.Component;

@Component
public class UserRoleTypeFinder {
    private final UserRoleTypeRepository userRoleTypeRepository;

    public UserRoleTypeFinder(UserRoleTypeRepository userRoleTypeRepository) {
        this.userRoleTypeRepository = userRoleTypeRepository;
    }


    public UserRoleType findByUserRoleEnum(final UserRoleEnum userRoleEnum) {
        return userRoleTypeRepository.findByUserRoleEnum(userRoleEnum)
                .orElseThrow(() -> new NotFound("User role type not found " +
                        "by user role enum."));
    }
}
