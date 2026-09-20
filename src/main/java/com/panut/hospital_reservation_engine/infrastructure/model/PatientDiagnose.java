package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.Immutable;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "patient_diagnoses")
@Getter
@Immutable
public class PatientDiagnose {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id", updatable = false)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false, updatable = false)
    private Patient patient;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "diagnosis_id", nullable = false, updatable = false)
    private Diagnose diagnose;

    @CreationTimestamp
    @Column(name = "diagnosed_at", nullable = false, updatable = false)
    private LocalDateTime diagnosedAt;


    protected PatientDiagnose() {

    }

    @Builder
    public PatientDiagnose(Patient patient,
                           Diagnose diagnose,
                           LocalDateTime diagnosedAt) {
        this.patient = patient;
        this.diagnose = diagnose;
        this.diagnosedAt = diagnosedAt;
    }

    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Model is immutable.");
    }
}
