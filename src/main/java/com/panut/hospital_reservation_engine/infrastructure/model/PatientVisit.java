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
@Table(name = "patient_Visits")
@Getter
public class PatientVisit {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "visit_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID visitId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false, updatable = false)
    private Patient patient;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "doctor_id", nullable = false, updatable = false)
    private Doctor doctor;

    @NotNull
    @Column(name = "visit_date", nullable = false)
    private LocalDateTime visitDate;

    @NotBlank
    @Length(max = 700)
    @Column(name = "diagnosis", nullable = false, columnDefinition = "TEXT")
    private String diagnosis;

    protected PatientVisit() {

    }

    @Builder
    public PatientVisit(Patient patient,
                        Doctor doctor,
                        LocalDateTime visitDate,
                        String diagnosis) {
        this.patient = patient;
        this.doctor = doctor;
        this.visitDate = visitDate;
        this.diagnosis = diagnosis;
    }
}
