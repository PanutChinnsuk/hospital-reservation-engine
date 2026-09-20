package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;
import lombok.Getter;

import java.util.UUID;

@Entity
@Table(name = "queue_entries")
@Getter
public class QueueEntry {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "entry_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID entryId;

    @NotNull
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "queue_id", nullable = false, updatable = false)
    private Queue queue;

    @NotNull
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "patient_id", nullable = false, updatable = false)
    private Patient patient;

    @PositiveOrZero
    @NotNull
    @Column(name = "queue_number", nullable = false)
    private Integer queueNumber;

    protected QueueEntry() {

    }

    @Builder
    public QueueEntry(Queue queue,
                      Patient patient,
                      Integer queueNumber) {
        this.queue = queue;
        this.patient = patient;
        this.queueNumber = queueNumber;
    }
}
