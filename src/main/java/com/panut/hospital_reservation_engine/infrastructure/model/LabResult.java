package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.annotations.Immutable;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "lab_results")
@Getter
@DynamicInsert
@DynamicUpdate
public class LabResult {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "result_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID resultId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "order_id", nullable = false, updatable = false)
    private LabOrder labOrder;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "test_id", nullable = false, updatable = false)
    private LabTest labTest;

    @NotBlank
    @Length(max = 700)
    @Column(name = "result", nullable = false, columnDefinition = "TEXT")
    private String result;


    @Column(name = "completed_at")
    private LocalDateTime completedAt;


    protected LabResult() {

    }

    @Builder
    public LabResult(LabOrder labOrder,
                     LabTest labTest,
                     String result,
                     LocalDateTime completedAt) {
        this.labOrder = labOrder;
        this.labTest = labTest;
        this.result = result;
        this.completedAt = completedAt;

    }
}
