package com.panut.hospital_reservation_engine.application.backend.users.role;

import com.panut.hospital_reservation_engine.infrastructure.model.UserRole;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRoleRepository;
import org.springframework.stereotype.Component;

@Component
public class UserRoleEntityManager {
    private final UserRoleRepository userRoleRepository;


    public UserRoleEntityManager(UserRoleRepository userRoleRepository) {
        this.userRoleRepository = userRoleRepository;
    }



    public UserRole save(final UserRole userRole) {
        return userRoleRepository.save(userRole);
    }
}
