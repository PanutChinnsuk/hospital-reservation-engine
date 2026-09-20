package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.statuslist.surgery.SurgeryStatus;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "surgeries")
@Getter
@DynamicUpdate
@DynamicInsert
public class Surgery {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "surgery_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID surgeryId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false, updatable = false)
    private Patient patient;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "operating_room_id", nullable = false)
    private OperatingRoom operatingRoom;

    @NotNull
    @Column(name = "scheduled_at", nullable = false)
    private LocalDateTime scheduledAt;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private SurgeryStatus surgeryStatus;

    protected Surgery() {

    }

    @Builder
    public Surgery(Patient patient,
                   OperatingRoom operatingRoom,
                   LocalDateTime scheduledAt) {
        this.patient = patient;
        this.operatingRoom = operatingRoom;
        this.scheduledAt = scheduledAt;
    }

    @PrePersist
    private void defaultValue() {
        this.surgeryStatus = SurgeryStatus.ON_SCHEDULING;
    }


}
