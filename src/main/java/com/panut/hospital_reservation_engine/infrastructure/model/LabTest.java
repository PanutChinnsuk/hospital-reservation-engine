package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.math.BigDecimal;
import java.util.UUID;

@Entity
@Table(name = "lab_tests")
@Getter
public class LabTest {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "test_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID testId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "laboratory_id", nullable = false, updatable = false)
    private Laboratory laboratory;

    @NotBlank
    @Length(max = 140)
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @NotNull
    @PositiveOrZero
    @Column(name = "price", nullable = false, precision = 12, scale = 2)
    private BigDecimal price;

    protected LabTest() {

    }

    @Builder
    public LabTest(Laboratory laboratory,
                   String name,
                   BigDecimal price) {
        this.laboratory = laboratory;
        this.name = name;
        this.price = price;

    }
}
