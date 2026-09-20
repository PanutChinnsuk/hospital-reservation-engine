package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.statuslist.queue.QueueStatusEnum;
import com.panut.hospital_reservation_engine.core.model.statuslist.reservation.ReservationStatusEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "queues")
@Getter
public class Queue {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "queue_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID queueId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "clinic_id", nullable = false, updatable = false)
    private Clinic clinic;

    @NotNull
    @Column(name = "queue_date", nullable = false, updatable = false)
    private LocalDateTime queueDate;

    @NotBlank
    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private QueueStatusEnum queueStatusEnum;


    protected Queue() {

    }

    @Builder
    public Queue(Clinic clinic,
                 LocalDateTime queueDate,
                 QueueStatusEnum queueStatusEnum) {
        this.clinic = clinic;
        this.queueDate = queueDate;
        this.queueStatusEnum = queueStatusEnum;
    }

}
