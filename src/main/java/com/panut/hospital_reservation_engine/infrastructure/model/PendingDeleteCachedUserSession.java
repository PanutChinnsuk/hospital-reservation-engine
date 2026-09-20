package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "pending_delete_cached_user_sessions")
@Getter
public class PendingDeleteCachedUserSession {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id;

    @NotNull
    @Column(name = "cached_session_id", nullable = false, updatable = false,
    columnDefinition = "BINARY(16)")
    private UUID cachedSessionId;

    @NotNull
    @Column(name = "completed", nullable = false)
    private Boolean completed;

    @NotNull
    @Column(name = "pending_expires_at", nullable = false, updatable = false)
    private LocalDateTime pendingExpiresAt;

    protected PendingDeleteCachedUserSession() {

    }

    @Builder
    public PendingDeleteCachedUserSession(UUID cachedSessionId,
                                          LocalDateTime pendingExpiresAt) {
        this.cachedSessionId = cachedSessionId;
        this.pendingExpiresAt = pendingExpiresAt;
    }


    @PrePersist
    public void defaultValue() {
        this.completed = false;
        this.pendingExpiresAt = pendingExpiresAt;
    }
}
