package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "clinics")
@Getter
public class Clinic {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "clinic_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID clinicId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "branch_id", nullable = false)
    private Branch branch;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @NotBlank
    @Length(max = 100)
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    protected Clinic() {

    }

    @Builder
    public Clinic(Branch branch,
                  Department department,
                  String name) {
        this.branch = branch;
        this.department = department;
        this.name = name;
    }
}
