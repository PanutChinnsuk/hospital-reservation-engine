package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

import java.util.UUID;

@Entity
@Table(name = "staff_roles")
@Immutable
@Getter
public class StaffRole {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id;


    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "staff_id", nullable = false, updatable = false)
    private Staff staff;


    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "staff_role_id", nullable = false, updatable = false)
    private StaffRoleType staffRoleType;


    protected StaffRole() {

    }

    @Builder
    public StaffRole(Staff staff,
                     StaffRoleType staffRoleType) {
        this.staff = staff;
        this.staffRoleType = staffRoleType;
    }


    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Model is immutable.");
    }
}
