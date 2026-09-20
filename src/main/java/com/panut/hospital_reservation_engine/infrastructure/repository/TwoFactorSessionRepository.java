package com.panut.hospital_reservation_engine.infrastructure.repository;



import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface TwoFactorSessionRepository extends
        JpaRepository<TwoFactorSession, UUID> {


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @EntityGraph(attributePaths = {"user", "twoFactorCode"})
    Optional<TwoFactorSession> findBySessionId(UUID sessionId);
}
