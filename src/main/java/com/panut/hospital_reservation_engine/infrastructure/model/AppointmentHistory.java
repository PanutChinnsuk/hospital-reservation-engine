package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.statuslist.appointment.AppointmentStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "appointment_history")
@Getter
public class AppointmentHistory {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "history_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID historyId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "appointment_id", nullable = false, updatable = false)
    private Appointment appointment;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "old_status", nullable = false, updatable = false)
    private AppointmentStatus oldStatus;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "new_status", nullable = false, updatable = false)
    private AppointmentStatus newStatus;

    @NotNull
    @Column(name = "changed_at", nullable = false, updatable = false)
    private LocalDateTime changedAt;

    protected AppointmentHistory() {


    }

    @Builder
    public AppointmentHistory(Appointment appointment,
                              AppointmentStatus oldStatus,
                              AppointmentStatus newStatus) {
        this.appointment = appointment;
        this.oldStatus = oldStatus;
        this.newStatus = newStatus;
    }


    @PrePersist
    private void defaultValue() {

        if (oldStatus == null && newStatus == null) {
            this.oldStatus = AppointmentStatus.CREATED;
            this.newStatus = this.appointment.getAppointmentStatus();
        }
    }
}
