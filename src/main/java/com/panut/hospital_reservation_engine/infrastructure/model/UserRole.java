package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

import java.util.UUID;

@Entity
@Table(name = "user_roles")
@Immutable
@Getter
public class UserRole {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false)
    private User user;


    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_role_id", nullable = false, updatable = false)
    private UserRoleType userRoleType;


    protected UserRole() {

    }

    @Builder
    public UserRole(User user,
                    UserRoleType userRoleType) {
        this.user = user;
        this.userRoleType = userRoleType;
    }

    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Model is immutable");
    }



}
