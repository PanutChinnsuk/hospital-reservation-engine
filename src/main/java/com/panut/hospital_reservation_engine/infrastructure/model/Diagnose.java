package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "diagnoses")
@Getter
public class Diagnose {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "diagnosis_id", updatable = false)
    private UUID diagnosisId;

    @NotBlank
    @Length(max = 40)
    @Column(name = "code", nullable = false, updatable = false, unique = false)
    private String code;

    @NotBlank
    @Length(max = 190)
    @Column(name = "name", nullable = false, unique = false)
    private String name;

    @NotBlank
    @Length(max = 500)
    @Column(name = "description", nullable = false)
    private String description;

    protected Diagnose() {

    }

    @Builder
    public Diagnose(String code,
                    String name,
                    String description) {
        this.code = code;
        this.name = name;
        this.description = description;
    }


}
