package com.panut.hospital_reservation_engine.infrastructure.repository;

import com.panut.hospital_reservation_engine.infrastructure.model.PendingDeleteCachedUserSession;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Set;
import java.util.UUID;

@Repository
public interface PendingDeleteCachedUserSessionRepository
        extends JpaRepository<PendingDeleteCachedUserSession, Long>{

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT DISTINCT pd.cachedSessionId FROM PendingDeleteCachedUserSession pd" +
            " WHERE pd.completed = false" +
            " AND pd.pendingExpiresAt >= :currentDatetime")
    List<UUID> getPendings(@Param("currentDatetime")LocalDateTime currentDatetime,
                           Pageable pageable);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE PendingDeleteCachedUserSession pd" +
            " SET pd.completed = true WHERE pd.cachedSessionId IN :keys")
    void completeKeys(@Param("keys")List<UUID> keys);
}
