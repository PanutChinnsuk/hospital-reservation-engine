package com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel;

import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.version.EntityWithVersion;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "user_refresh_tokens")
@Getter
public class UserRefreshToken implements VersionedAuthenticationSession {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @Column(name = "refresh_token_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID sessionId = UUID.randomUUID();

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "session_id", nullable = false, updatable = false)
    private UserSession userSession;

    @NotNull
    @Column(name = "expires_at", nullable = false, updatable = false)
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

    protected UserRefreshToken() {

    }

    @Builder
    public UserRefreshToken(UserSession userSession,
                            LocalDateTime expiresAt,
                            String clientAddress) {
        this.userSession = userSession;
        this.expiresAt = expiresAt;
        this.clientAddress = clientAddress;
    }

    @PrePersist
    private void defaultValue() {
        revoked = false;
    }

    @Override
    public UserSession getSession() {
        return userSession;
    }

    @Override
    public User getUser() {
        return userSession.getUser();
    }



    @Override
    public void revoke() {
        this.revoked = true;
    }


}
