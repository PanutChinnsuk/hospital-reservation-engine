package com.panut.hospital_reservation_engine.infrastructure.repository;

import com.panut.hospital_reservation_engine.infrastructure.model.UserOneTimeRecoveryCode;
import jakarta.persistence.LockModeType;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;

@Repository
public interface UserOneTimeRecoveryCodeRepository extends
        JpaRepository<UserOneTimeRecoveryCode, Long> {



    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT c FROM UserOneTimeRecoveryCode c" +
            " WHERE c.user.userId = :userId" +
            " AND c.revoked = false")
    List<UserOneTimeRecoveryCode> findByUserId(@Param("userId")UUID userId,
                                                   Pageable pageable);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT c.codeId FROM UserOneTimeRecoveryCode c" +
            " WHERE c.user.userId = :userId" +
            " AND c.revoked = false")
    List<Long> findAllByUserId(@Param("userId")UUID userId);


    @Modifying(flushAutomatically = true, clearAutomatically = true)
    @Query("UPDATE UserOneTimeRecoveryCode c SET c.revoked = true" +
            " WHERE c.codeId IN :codeIds")
    void revokeAll(@Param("codeids")List<Long> codeIds);

}
