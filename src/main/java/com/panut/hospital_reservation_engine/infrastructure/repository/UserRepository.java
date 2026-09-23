package com.panut.hospital_reservation_engine.infrastructure.repository;

import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;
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
    @EntityGraph(attributePaths = {"userRoles", "userRoles.userRoleType",
    "userEmail"})
    Optional<User> findByUsername(String username);



    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query(value = "SELECT u FROM User u WHERE u.userId = :userId")
    @EntityGraph(attributePaths = {"userEmail"})
    Optional<User> findByIdForTwoFactorRequest(@Param("userId") UUID userId);


    @Query(value = "SELECT u FROM User u" +
            " LEFT JOIN FETCH u.userRoles ur" +
            " LEFT JOIN FETCH ur.userRoleType" +
            " WHERE u.userId = :userId")
    Optional<User> findByIdForAuthority(@Param("userId") UUID userId);


    boolean existsByUsername(String username);
}
