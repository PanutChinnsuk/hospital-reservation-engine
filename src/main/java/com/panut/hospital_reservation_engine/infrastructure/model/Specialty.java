package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "specialties")
@Getter
public class Specialty {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "specialty_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID specialtyId;

    @NotBlank
    @Length(max = 90)
    @Column(name = "name", nullable = false, unique = true)
    private String name;


    @NotBlank
    @Length(max = 500)
    @Column(name = "description", nullable = false, columnDefinition = "TEXT")
    private String description;

    protected Specialty() {

    }


    @Builder
    public Specialty(String name,
                     String description) {
        this.name = name;
        this.description = description;
    }


}
