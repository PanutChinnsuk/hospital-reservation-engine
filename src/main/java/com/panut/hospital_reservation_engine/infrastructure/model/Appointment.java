package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.statuslist.appointment.AppointmentStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "appointments")
@Getter
@DynamicInsert
@DynamicUpdate
public class Appointment {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "appointment_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID appointmentId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false, updatable = false)
    private Patient patient;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "clinic_id", nullable = false)
    private Clinic clinic;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "appointment_type_id", nullable = false)
    private AppointmentType appointmentType;

    @NotNull
    @Column(name = "appointment_date", nullable = false)
    private LocalDateTime appointmentDate;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private AppointmentStatus appointmentStatus;

    @NotBlank
    @Length(max = 700)
    @Column(name = "notes", nullable = false, columnDefinition = "TEXT")
    private String notes;

    protected Appointment() {

    }

    @Builder
    public Appointment(Patient patient,
                       Doctor doctor,
                       Clinic clinic,
                       AppointmentType appointmentType,
                       LocalDateTime appointmentDate,

                       String notes) {
        this.patient = patient;
        this.doctor = doctor;
        this.clinic = clinic;
        this.appointmentType = appointmentType;
        this.appointmentDate = appointmentDate;

        this.notes = notes;


    }

    @PrePersist
    private void defaultValue() {
        this.appointmentStatus = AppointmentStatus.ON_WAIT;

        if (this.notes.trim().isBlank()) {
            this.notes = "No notes attached to this appointment.";
        }
    }


}
