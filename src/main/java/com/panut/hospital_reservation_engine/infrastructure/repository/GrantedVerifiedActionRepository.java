package com.panut.hospital_reservation_engine.infrastructure.repository;

import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.GrantedVerifiedAction;
import jakarta.persistence.LockModeType;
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
public interface GrantedVerifiedActionRepository extends JpaRepository<
        GrantedVerifiedAction, UUID> {

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT gva FROM GrantedVerifiedAction gva" +
            " WHERE gva.user.userId = :userId" +
            " AND gva.action = :action" +
            " AND gva.revoked = false" +
            " AND expiresAt >= :currentDatetime" +
            " AND gva.jwtIndividualKey = :jwtIndividualKey")
    Optional<GrantedVerifiedAction> findForConsume(@Param("userId") UUID userId,
                                                   @Param("action")TwoFactorTypeEnum action,
                                                   @Param("currentDatetime")LocalDateTime currentDatetime,
                                                   @Param("jwtIndividualKey") UUID jwtIndividualKey);


    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT gva.actionId FROM GrantedVerifiedAction gva" +
            " WHERE gva.user.userId = :userId" +
            " AND gva.action = :action" +
            " AND gva.revoked = false" +
            " AND expiresAt >= :currentDatetime")
    List<Long> findForRevoke(@Param("userId") UUID userId,
                             @Param("action")TwoFactorTypeEnum action,
                             @Param("currentDatetime")LocalDateTime currentDatetime);


    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE GrantedVerifiedAction gva" +
            " SET gva.revoked = true WHERE" +
            " gva.actionId IN :actionIds")
    void clearGrantedVerifiedActions(@Param("actionIds")List<Long> actionIds);
}
