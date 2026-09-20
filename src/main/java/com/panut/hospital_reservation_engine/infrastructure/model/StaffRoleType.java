package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.rolelist.staff.StaffRoleEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

import java.util.UUID;

@Entity
@Table(name = "staff_roles_list")
@Immutable
@Getter
public class StaffRoleType {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "staff_role_id", updatable = false)
    private UUID staffRoleId;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "staff_role", updatable = false, nullable = false, unique = true)
    private StaffRoleEnum staffRoleEnum;


    protected StaffRoleType() {

    }

    @Builder
    public StaffRoleType(StaffRoleEnum staffRoleEnum) {
        this.staffRoleEnum = staffRoleEnum;
    }


    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Model is immutable");
    }
}
