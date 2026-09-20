package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "admissions")
@Getter
public class Admission {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "admission_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID admissionId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false, updatable = false)
    private Patient patient;

    @NotNull
    @Column(name = "admitted_at", nullable = false, updatable = false)
    private LocalDateTime admittedAt = LocalDateTime.now();

    @NotNull
    @Column(name = "discharged_at", nullable = false)
    private LocalDateTime dischargedAt;

    @NotBlank
    @Length(max = 700)
    @Column(name = "reason", nullable = false, columnDefinition = "TEXT")
    private String reason;


    protected Admission() {

    }

    @Builder
    public Admission(Patient patient,
                     LocalDateTime dischargedAt,
                     String reason) {
        this.patient = patient;
        this.dischargedAt = dischargedAt;
        this.reason = reason;
    }
}
