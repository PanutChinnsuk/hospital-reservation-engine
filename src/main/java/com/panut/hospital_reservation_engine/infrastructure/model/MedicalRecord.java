package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.infolist.medicalrecord.MedicalRecordTypeEnum;
import com.panut.hospital_reservation_engine.core.model.statuslist.invoice.InvoiceStatusEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Builder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Immutable;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "medical_records")
@DynamicUpdate
public class MedicalRecord {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "record_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID record_id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false, updatable = false)
    private Patient patient;

    @NotNull
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "visit_id", nullable = false, updatable = false, unique = false)
    private PatientVisit patientVisit;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "record_type", nullable = false)
    private MedicalRecordTypeEnum medicalRecordTypeEnum;

    @NotBlank
    @Size(max = 1000)
    @Column(name = "content", nullable = false, columnDefinition = "LONGTEXT")
    private String content;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    protected MedicalRecord() {

    }

    @Builder
    public MedicalRecord(Patient patient,
                         PatientVisit patientVisit,
                         MedicalRecordTypeEnum medicalRecordTypeEnum,
                         String content) {
        this.patient = patient;
        this.patientVisit = patientVisit;
        this.medicalRecordTypeEnum = medicalRecordTypeEnum;
        this.content = content;

    }

}
