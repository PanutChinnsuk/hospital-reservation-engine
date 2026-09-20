package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "prescription_items")
@Getter
@DynamicInsert
@DynamicUpdate
public class PrescriptionItem {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "prescription_item_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID prescriptionItemId;


    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "prescription_id", nullable = false, updatable = false)
    private Prescription prescription;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "medication_id", nullable = false, updatable = false)
    private Medication medication;

    @Positive
    @NotNull
    @Column(name = "quantity", nullable = false)
    private Integer quantity;


    @NotBlank
    @Length(max = 700)
    @Column(name = "instructions", nullable = false, columnDefinition = "TEXT")
    private String instructions;

    protected PrescriptionItem() {

    }

    @Builder
    public PrescriptionItem(Prescription prescription,
                            Medication medication,
                            Integer quantity,
                            String instructions) {
        this.prescription = prescription;
        this.medication = medication;
        this.quantity = quantity;
        this.instructions = instructions;
    }


}
