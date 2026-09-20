package com.panut.hospital_reservation_engine.infrastructure.repository;



import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserRefreshToken;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface UserRefreshTokenRepository extends
        JpaRepository<UserRefreshToken, UUID> {


    @Query("SELECT urt FROM UserRefreshToken urt" +
            " JOIN FETCH urt.userSession us" +
            " JOIN FETCH us.user u" +
            " JOIN FETCH u.userRoles ur" +
            " JOIN FETCH ur.userRoleType" +
            " WHERE urt.sessionId = :refreshTokenId")
    Optional<UserRefreshToken> getForValidation(@Param("refreshTokenId") UUID refreshTokenId);
}
