package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.Immutable;

import java.util.UUID;

@Entity
@Table(name = "doctor_specialties")
@Immutable
@Getter
public class DoctorSpecialty {
    @Id
    private UUID id;

    @NotNull
    @MapsId
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "doctor_id", nullable = false, updatable = false)
    private Doctor doctor;


    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "specialty_id", nullable = false, updatable = false)
    private Specialty specialty;


    protected DoctorSpecialty() {

    }

    @Builder
    public DoctorSpecialty(Doctor doctor,
                           Specialty specialty) {
        this.doctor = doctor;
        this.specialty = specialty;
    }

    @PreUpdate
    public void preventUpdate() {
        throw new IllegalStateException("Model is immutable.");
    }
}
