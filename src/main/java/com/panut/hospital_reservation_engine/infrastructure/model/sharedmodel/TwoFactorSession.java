package com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel;

import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.exception.Forbidden;
import com.panut.hospital_reservation_engine.infrastructure.model.TwoFactorCode;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.version.EntityVersion;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUserSession;
import io.jsonwebtoken.Claims;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Entity
@Table(name = "two_factor_sessions")
@Getter
public class TwoFactorSession implements VersionedAuthenticationSession{
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @Column(name = "session_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID sessionId = UUID.randomUUID();

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private User user;

    @NotNull
    @Column(name = "jwt_individual_key", updatable = false, columnDefinition = "BINARY(16)")
    private UUID userSessionJwtIndividualKey;

    @NotNull
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "two_factor_code_id", nullable = false, updatable = false)
    private TwoFactorCode twoFactorCode;

    @NotNull
    @Column(name = "expires_at", nullable = false)
    private LocalDateTime expiresAt;

    @NotNull
    @Column(name = "revoked", nullable = false)
    private Boolean revoked;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @NotBlank
    @Column(name = "client_address", nullable = false, updatable = false)
    private String clientAddress;



    protected TwoFactorSession() {

    }

    @Builder
    public TwoFactorSession(User user,
                            LocalDateTime expiresAt,
                            String clientAddress,
                            TwoFactorCode twoFactorCode,
                            UUID userSessionJwtIndividualKey) {
        this.user = user;
        this.expiresAt = expiresAt;
        this.clientAddress = clientAddress;
        this.twoFactorCode = twoFactorCode;
        this.userSessionJwtIndividualKey = userSessionJwtIndividualKey;
    }




    public void replaceExpiry(final LocalDateTime replace) {
        this.expiresAt = replace;
    }

    @PrePersist
    private void defaultValue() {
        revoked = false;
    }

    @Override
    public UserSession getSession() {
        throw new Forbidden("Two factor session does not contain any user session.");
    }

    @Override
    public void revoke() {
        this.revoked = true;
    }

    @Transient
    private Claims parsedToken;

    public void setParsedToken(Claims parsedToken) {
        this.parsedToken = parsedToken;
    }

    public Claims getParsedToken() {
        if (parsedToken == null) {
            throw new IllegalStateException("Parsed token is not set.");
        }
        return parsedToken;
    }
}
