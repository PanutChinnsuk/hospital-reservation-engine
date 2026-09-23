package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

import java.time.LocalDateTime;
import java.util.UUID;


@Entity
@Table(name = "granted_verified_actions")
@Getter
public class GrantedVerifiedAction {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "action_id", updatable = false)
    private Long actionId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private User user;

    @NotNull
    @Column(name = "jwt_individual_key", columnDefinition = "BINARY(16)")
    private UUID jwtIndividualKey;

    @NotNull
    @Column(name = "expires_at", nullable = false, updatable = false)
    private LocalDateTime expiresAt;

    @NotNull
    @Column(name = "revoked", nullable = false)
    private Boolean revoked;

    @NotBlank
    @Enumerated(EnumType.STRING)
    @Column(name = "action")
    private TwoFactorTypeEnum action;

    protected GrantedVerifiedAction() {

    }

    @Builder
    public GrantedVerifiedAction(User user,
                                 UUID jwtIndividualKey,
                                 LocalDateTime expiresAt,
                                 TwoFactorTypeEnum action) {
        this.user = user;
        this.jwtIndividualKey = jwtIndividualKey;
        this.expiresAt = expiresAt;
        this.action = action;
    }


    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Model is immutable.");
    }

    @PrePersist
    private void defaultValue() {
        this.revoked = false;
    }


    public void revoke() {
        this.revoked = true;
    }

}
