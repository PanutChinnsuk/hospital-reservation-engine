package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Immutable;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "notifications")
@Getter
@Immutable
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "notification_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID notificationId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private User user;

    @NotBlank
    @Length(max = 190)
    @Column(name = "title", nullable = false, updatable = false)
    private String title;

    @NotBlank
    @Length(max = 500)
    @Column(name = "message", nullable = false, updatable = false, columnDefinition = "TEXT")
    private String message;

    @NotNull
    @Column(name = "read_status", nullable = false, updatable = false)
    private Boolean readStatus;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected Notification() {

    }

    @Builder
    public Notification(User user,
                        String title,
                        String message,
                        Boolean readStatus) {
        this.user = user;
        this.title = title;
        this.message = message;
        this.readStatus = readStatus;
    }

    @PrePersist
    private void defaultValue() {
        this.readStatus = false;
    }

    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Model is immutable.");
    }
}
