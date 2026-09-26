package com.panut.hospital_reservation_engine.application.backend.users.role;

import com.panut.hospital_reservation_engine.infrastructure.model.UserRoleType;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRoleTypeRepository;
import org.springframework.stereotype.Component;

@Component
public class UserRoleTypeEntityManager {
    private final UserRoleTypeRepository userRoleTypeRepository;


    public UserRoleTypeEntityManager(UserRoleTypeRepository userRoleTypeRepository) {
        this.userRoleTypeRepository = userRoleTypeRepository;
    }


    public UserRoleType save(final UserRoleType userRoleType) {
        return userRoleTypeRepository.save(userRoleType);
    }
}
