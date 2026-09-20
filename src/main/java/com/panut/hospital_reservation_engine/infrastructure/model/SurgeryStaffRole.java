package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

@Entity
@Table(name = "surgery_staff_roles")
@Immutable
@Getter
public class SurgeryStaffRole {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id;


    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "surgery_staff_id", nullable = false, updatable = false)
    private SurgeryStaff surgeryStaff;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "surgery_staff_role_id", nullable = false, updatable = false)
    private SurgeryStaffRoleType surgeryStaffRoleType;


    protected SurgeryStaffRole() {

    }

    @Builder
    public SurgeryStaffRole(SurgeryStaff surgeryStaff,
                            SurgeryStaffRoleType surgeryStaffRoleType) {
        this.surgeryStaff = surgeryStaff;
        this.surgeryStaffRoleType = surgeryStaffRoleType;
    }

    @PreUpdate
    public void preventUpdate() {
        throw new IllegalStateException("Model is immutable.");
    }

}
