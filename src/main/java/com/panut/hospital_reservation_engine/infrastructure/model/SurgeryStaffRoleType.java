package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.rolelist.staff.SurgeryRoleEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

import java.util.UUID;

@Entity
@Table(name = "surgery_staff_roles_list")
@Immutable
@Getter
public class SurgeryStaffRoleType {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "surgery_staff_role_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID surgeryStaffRoleId;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "surgery_staff_role", nullable = false, updatable = false, unique = true)
    private SurgeryRoleEnum surgeryRoleEnum;


    protected SurgeryStaffRoleType() {

    }

    @Builder
    public SurgeryStaffRoleType(SurgeryRoleEnum surgeryRoleEnum) {
        this.surgeryRoleEnum = surgeryRoleEnum;
    }

    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Model is immutable.");
    }
}
