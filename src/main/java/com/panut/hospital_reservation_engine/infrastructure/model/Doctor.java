package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "doctors")
@Getter
@DynamicUpdate
@DynamicInsert
public class Doctor {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "doctor_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID doctorId;

    @NotNull
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "staff_id", nullable = false, updatable = false, unique = true)
    private Staff staff;

    @NotBlank
    @Length(max = 140)
    @Column(name = "specialization", nullable = false)
    private String specialization;

    @NotNull
    @PositiveOrZero
    @Column(name = "consultation_fee", nullable = false, scale = 2, precision = 12)
    private BigDecimal consultationFee;

    protected Doctor() {

    }

    @Builder
    public Doctor(Staff staff,
                  String specialization,
                  BigDecimal consultationFee) {
        this.staff = staff;
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

}
