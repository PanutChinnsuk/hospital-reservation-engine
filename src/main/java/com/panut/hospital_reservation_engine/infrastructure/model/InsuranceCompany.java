package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "insurance_companies")
@Getter
public class InsuranceCompany {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "insurance_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID insuranceId;

    @NotBlank
    @Length(max = 140)
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @NotBlank
    @Length(max = 500)
    @Column(name = "contact", nullable = false, columnDefinition = "TEXT")
    private String contact;


    protected InsuranceCompany() {

    }

    @Builder
    public InsuranceCompany(String name,
                            String contact) {
        this.name = name;
        this.contact = contact;
    }
}
