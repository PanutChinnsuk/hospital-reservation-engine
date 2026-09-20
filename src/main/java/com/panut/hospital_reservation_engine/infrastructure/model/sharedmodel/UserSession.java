package com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel;

import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.version.EntityVersion;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUserSession;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Entity
@Table(name = "user_sessions")
@Getter
public class UserSession implements VersionedAuthenticationSession{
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

    protected UserSession() {

    }

    @Builder
    public UserSession(User user,
                       LocalDateTime expiresAt,
                       String clientAddress) {
        this.user = user;
        this.expiresAt = expiresAt;
        this.clientAddress = clientAddress;
    }

    public void extend(final int minutes) {
        this.expiresAt = LocalDateTime.now()
                .plus(minutes, ChronoUnit.MINUTES);
    }

    public long getRemainingMinutes() {
        long remaining = Duration.between(LocalDateTime.now(),
                        expiresAt).toMinutes();

        if (remaining <= 0) throw new IllegalStateException("Invalid remaining expiry minutes.");

        return remaining;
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
        return this;
    }

    @Override
    public void revoke() {
        this.revoked = true;
    }

    public CachedUserSession toCachedExactUserSession() {

        return new CachedUserSession(version,
                sessionId, user.toCachedUser(),
                expiresAt, revoked, clientAddress);
    }

    public CachedUserSession toCachedFutureCommitUserSession() {

        return new CachedUserSession(EntityVersion.getNextVersion(this),
                sessionId, user.toCachedUser(),
                expiresAt, revoked, clientAddress);
    }
}
