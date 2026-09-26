package com.panut.hospital_reservation_engine.application.backend.users.role.service;

import com.panut.hospital_reservation_engine.core.model.rolelist.user.UserRoleEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserRole;

import java.util.UUID;

public interface UserRoleService {
    UserRole addRole(final UUID userId,
                     final UserRoleEnum userRoleEnum);
    UserRole addDefaultRole(final User user);
}
