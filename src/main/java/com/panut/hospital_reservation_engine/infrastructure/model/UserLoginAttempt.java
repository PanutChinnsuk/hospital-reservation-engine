package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Immutable;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "user_login_attempts")
@Getter
@Immutable
public class UserLoginAttempt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private User user;

    @CreationTimestamp
    @Column(name = "at", nullable = false, updatable = false)
    private LocalDateTime at;

    @NotBlank
    @Column(name = "client_address", nullable = false, updatable = false)
    private String clientAddress;

    protected UserLoginAttempt() {

    }

    @Builder
    public UserLoginAttempt(User user,
                            String clientAddress) {
        this.user = user;
        this.clientAddress = clientAddress;
    }
}
