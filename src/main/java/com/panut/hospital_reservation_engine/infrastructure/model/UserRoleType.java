package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.rolelist.user.UserRoleEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

import java.util.UUID;

@Entity
@Table(name = "user_roles_list")
@Immutable
@Getter
public class UserRoleType {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "user_role_id", updatable = false)
    private UUID userRoleId;


    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "user_role", nullable = false, updatable = false, unique = false)
    private UserRoleEnum userRoleEnum;

    protected UserRoleType() {

    }

    @Builder
    public UserRoleType(UserRoleEnum userRoleEnum) {
        this.userRoleEnum = userRoleEnum;
    }



    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Model is immutable");
    }
}
