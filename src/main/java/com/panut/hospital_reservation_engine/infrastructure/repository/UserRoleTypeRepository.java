package com.panut.hospital_reservation_engine.infrastructure.repository;

import com.panut.hospital_reservation_engine.core.model.rolelist.user.UserRoleEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserRoleType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRoleTypeRepository extends JpaRepository<UserRoleType, UUID> {


    Optional<UserRoleType> findByUserRoleEnum(UserRoleEnum userRoleEnum);
    boolean existsByUserRoleEnum(UserRoleEnum userRoleEnum);
}
