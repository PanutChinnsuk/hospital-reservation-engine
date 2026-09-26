package com.panut.hospital_reservation_engine.infrastructure.repository;

import com.panut.hospital_reservation_engine.core.model.rolelist.user.UserRoleEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserRole;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserRoleRepository extends JpaRepository<UserRole, UUID> {



    @Query("SELECT CASE WHEN EXISTS (" +
            "SELECT ur FROM UserRole ur WHERE ur.user.userId = :userId" +
            " AND ur.userRoleType.userRoleEnum = :userRoleEnum) " +
            "THEN TRUE ELSE FALSE END")
    boolean alreadyExistForUser(@Param("userId") UUID userId,
                                @Param("userRoleEnum")UserRoleEnum userRoleEnum);
}
