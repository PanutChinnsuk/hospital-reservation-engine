package com.panut.hospital_reservation_engine.infrastructure.repository;

import com.panut.hospital_reservation_engine.infrastructure.model.UserLoginAttempt;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Repository
public interface UserLoginAttemptRepository extends JpaRepository<UserLoginAttempt, UUID> {

    @Query(value = "SELECT ula" +
            " FROM UserLoginAttempt ula WHERE ula.user.userId = :userId" +
            " AND ula.at >= :attemptThreshold" +
            " AND ula.clientAddress = :clientAddress")
    List<UserLoginAttempt> getUserLoginAttempts(
            @Param("userId") UUID userId,
            @Param("attemptThreshold") LocalDateTime attemptThreshold,
            Pageable pageable,
            @Param("clientAddress") String clientAddress);
}
