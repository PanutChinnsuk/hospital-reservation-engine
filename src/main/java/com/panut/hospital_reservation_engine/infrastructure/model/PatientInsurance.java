package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.Immutable;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "patient_insurances")
@Getter
@Immutable
public class PatientInsurance {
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
    @JoinColumn(name = "insurance_id", nullable = false, updatable = false)
    private InsuranceCompany insuranceCompany;

    @NotBlank
    @Length(max = 90)
    @Column(name = "policy_number", nullable = false, updatable = false)
    private String policyNumber;

    protected PatientInsurance() {

    }

    @Builder
    public PatientInsurance(Patient patient,
                            InsuranceCompany insuranceCompany,
                            String policyNumber) {
        this.patient = patient;
        this.insuranceCompany = insuranceCompany;
        this.policyNumber = policyNumber;
    }

    @PreUpdate
    private void preventUpdate() {
        throw new IllegalStateException("Model is immutable.");
    }


}
