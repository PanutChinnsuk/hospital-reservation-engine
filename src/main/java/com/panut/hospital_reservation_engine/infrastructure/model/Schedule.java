package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "schedules")
@Getter
public class Schedule {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "schedule_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID scheduleId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "doctor_id", nullable = false)
    private Doctor doctor;


    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "clinic_id", nullable = false)
    private Clinic clinic;

    @NotNull
    @Column(name = "start_time", nullable = false)
    private LocalDateTime startTime;

    @NotNull
    @Column(name = "end_time", nullable = false)
    private LocalDateTime endTime;

    protected Schedule() {

    }

    @Builder
    public Schedule(Doctor doctor,
                    Clinic clinic,
                    LocalDateTime startTime,
                    LocalDateTime endTime) {
        this.doctor = doctor;
        this.clinic = clinic;
        this.startTime = startTime;
        this.endTime = endTime;

    }



}
