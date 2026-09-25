package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;

@Entity
@Table(name = "user_one_time_recovery_codes")
@Getter
public class UserOneTimeRecoveryCode {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "code_id", updatable = false)
    private Long codeId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private User user;

    @NotBlank
    @Column(name = "code", nullable = false, updatable = false)
    private String code;

    @NotNull
    @Column(name = "revoked", nullable = false)
    private Boolean revoked;

    protected UserOneTimeRecoveryCode() {

    }

    @Builder
    public UserOneTimeRecoveryCode(User user,
                                   String code) {
        this.user = user;
        this.code = code;
    }


    @PrePersist
    private void defaultValue() {
        this.revoked = false;
    }


    public void revoked() {
        this.revoked = true;
    }
}
