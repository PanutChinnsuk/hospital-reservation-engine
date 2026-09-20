package com.panut.hospital_reservation_engine.infrastructure.repository;



import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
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
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Repository
public interface UserSessionRepository extends
        JpaRepository<UserSession, UUID> {


    @Query(value = "SELECT us FROM UserSession us" +
            " JOIN FETCH us.user u" +
            " JOIN FETCH u.userRoles ur" +
            " JOIN FETCH ur.userRoleType urt WHERE" +
            " us.sessionId = :sessionId")
    Optional<UserSession> findForValidation(@Param("sessionId") UUID sessionId);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<UserSession> findBySessionId(UUID sessionId);

    @Query(value = "SELECT us FROM UserSession us" +
            " LEFT JOIN FETCH us.user u" +
            " WHERE u.userId = :userId")
    List<UserSession> findAllByUserId(@Param("userId") UUID userId);

    @Query(value = "SELECT us FROM UserSession us" +
            " LEFT JOIN FETCH us.user u" +
            " WHERE u.userId = :userId" +
            " AND us.revoked = false" +
            " AND us.expiresAt >= :currentDatetime")
    List<UserSession> findAllByUserId(@Param("userId") UUID userId,
                                      @Param("currentDatetime") LocalDateTime currentDatetime,
                                      Pageable pageable);


    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE UserSession us SET us.revoked = true WHERE" +
            " us.revoked = false" +
            " AND us.expiresAt >= :currentDatetime" +
            " AND us.user.userId = :userId")
    void revokeAllSessionsOfUserId(@Param("userId") UUID userId,
                                   @Param("currentDatetime")LocalDateTime currentDatetime);

    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE UserSession us SET us.revoked = true WHERE" +
            " us.sessionId IN :sessionIds")
    void revokeAllSessions(@Param("sessionIds") Set<UUID> sessionIds);
}
