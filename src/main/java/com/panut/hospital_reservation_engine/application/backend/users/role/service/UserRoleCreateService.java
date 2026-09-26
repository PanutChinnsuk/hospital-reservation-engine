package com.panut.hospital_reservation_engine.application.backend.users.role.service;

import com.panut.hospital_reservation_engine.application.backend.users.role.UserRoleEntityManager;
import com.panut.hospital_reservation_engine.application.backend.users.role.query.UserRoleTypeFinder;
import com.panut.hospital_reservation_engine.application.backend.users.role.validator.UserRoleValidator;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.core.model.rolelist.user.UserRoleEnum;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserRole;
import com.panut.hospital_reservation_engine.infrastructure.model.UserRoleType;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRoleRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
public class UserRoleCreateService {
    private final UserRoleValidator userRoleValidator;
    private final UserRoleEntityManager userRoleEntityManager;
    private final UserRoleTypeFinder userRoleTypeFinder;
    private final UserFinder userFinder;

    public UserRoleCreateService(UserRoleValidator userRoleValidator,
                                 UserRoleEntityManager userRoleEntityManager,
                                 UserRoleTypeFinder userRoleTypeFinder,
                                 UserFinder userFinder) {
        this.userRoleValidator = userRoleValidator;
        this.userRoleEntityManager = userRoleEntityManager;
        this.userRoleTypeFinder = userRoleTypeFinder;
        this.userFinder = userFinder;
    }

    @OverloadHelper
    private UserRole create(final User user,
                            final UserRoleEnum userRoleEnum) {

        UserRoleType userRoleType = userRoleTypeFinder.findByUserRoleEnum(
                userRoleEnum
        );
        userRoleValidator.validateUserAlreadyHaveRole(user, userRoleType);


        UserRole userRole = userRoleEntityManager.save(
                UserRole.builder()
                        .userRoleType(userRoleType)
                        .user(user)
                        .build()
        );

        log.info("Created user role.");
        return userRole;
    }


    public UserRole createUserRole(final UUID userId,
                                   final UserRoleEnum userRoleEnum) {
        User user = userFinder.findGenericUser(userId);
        return create(user, userRoleEnum);
    }

    public UserRole createUserRole(final User user,
                                   final UserRoleEnum userRoleEnum) {
        return create(user, userRoleEnum);
    }
}
