package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.infolist.room.RoomTypeEnum;
import com.panut.hospital_reservation_engine.core.model.statuslist.reservation.ReservationStatusEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.DynamicInsert;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "reservations")
@Getter
@DynamicInsert
public class Reservation {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "reservation_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID reservationId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false, updatable = false)
    private Patient patient;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "resource_id", nullable = false, updatable = false)
    private Resource resource;

    @NotNull
    @Column(name = "reserved_from", nullable = false, updatable = false)
    private LocalDateTime reservedFrom;

    @NotNull
    @Column(name = "reserved_until", nullable = false, updatable = false)
    private LocalDateTime reservedUntil;

    @Positive
    @NotNull
    @Column(name = "reserved_amount", nullable = false, updatable = false)
    private Integer reservedAmount;

    @NotBlank
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private ReservationStatusEnum reservationStatusEnum;

    protected Reservation() {

    }

    @Builder
    public Reservation(Patient patient,
                       Resource resource,
                       LocalDateTime reservedFrom,
                       LocalDateTime reservedUntil,
                       Integer reservedAmount,
                       ReservationStatusEnum reservationStatusEnum) {
        this.patient = patient;
        this.resource = resource;
        this.reservedFrom = reservedFrom;
        this.reservedUntil = reservedUntil;
        this.reservedAmount = reservedAmount;
        this.reservationStatusEnum = reservationStatusEnum;
    }


}
