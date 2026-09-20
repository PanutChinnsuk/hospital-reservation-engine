package com.panut.hospital_reservation_engine.infrastructure.repository;

import com.panut.hospital_reservation_engine.infrastructure.model.User;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRepository extends JpaRepository<User, UUID> {


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @EntityGraph(attributePaths = {"userRoles", "userRoles.userRoleType"})
    Optional<User> findByUsername(String username);



    @Query(value = "SELECT u FROM User u" +
            " LEFT JOIN FETCH u.userRoles ur" +
            " LEFT JOIN FETCH ur.userRoleType" +
            " WHERE u.userId = :userId")
    Optional<User> findByIdForAuthority(@Param("userId") UUID userId);
}
