package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "medications")
@Getter
public class Medication {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "medication_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID medicationId;

    @NotBlank
    @Length(max = 190)
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @NotBlank
    @Length(max = 190)
    @Column(name = "manufacturer", nullable = false, unique = true)
    private String manufacturer;

    @NotBlank
    @Length(max = 90)
    @Column(name = "dosage", nullable = false, unique = true)
    private String dosage;

    protected Medication() {

    }

    @Builder
    public Medication(String name,
                      String manufacturer,
                      String dosage) {
        this.name = name;
        this.manufacturer = manufacturer;
        this.dosage = dosage;
    }
}
