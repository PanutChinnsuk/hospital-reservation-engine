package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.Immutable;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "audit_logs")
@Getter
@Immutable
@DynamicInsert
public class AuditLog {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "log_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID logId;

    @NotBlank
    @Length(max = 95)
    @Column(name = "user_id", nullable = false, updatable = false)
    private String userId = "Undefined";

    @NotBlank
    @Length(max = 95)
    @Column(name = "action", nullable = false, updatable = false)
    private String action;

    @NotBlank
    @Length(max = 95)
    @Column(name = "entity_name", nullable = false, updatable = false)
    private String entityName;

    @NotBlank
    @Length(max = 240)
    @Column(name = "entity_id", nullable = false, updatable = false)
    private String entityId = "Undefined";

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected AuditLog() {

    }

    @Builder
    public AuditLog(String userId,
                    String action,
                    String entityName,
                    String entityId) {
        this.userId = userId == null ? this.userId : userId;
        this.action = action;
        this.entityName = entityName;
        this.entityId = entityId == null ? this.entityId : entityId;
    }

    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Model is immutable.");
    }

    @PrePersist
    private void defaultValue() {
        if (userId == null) {
            userId = "Pre-authenticated user.";
        }
    }

}
