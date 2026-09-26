package com.panut.hospital_reservation_engine.application.backend.users.role.impl;

import com.panut.hospital_reservation_engine.application.backend.users.role.service.UserRoleCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.role.service.UserRoleService;
import com.panut.hospital_reservation_engine.core.model.rolelist.user.UserRoleEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserRole;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserRoleServiceImpl implements UserRoleService {
    private final UserRoleCreateService userRoleCreateService;

    public UserRoleServiceImpl(UserRoleCreateService userRoleCreateService) {
        this.userRoleCreateService = userRoleCreateService;
    }

    @Override
    public UserRole addRole(final UUID userId,
                            final UserRoleEnum userRoleEnum) {
        return userRoleCreateService.createUserRole(userId, userRoleEnum);
    }

    @Override
    public UserRole addDefaultRole(final User user) {
        return userRoleCreateService.createUserRole(user,
                UserRoleEnum.Civilian);
    }
}
