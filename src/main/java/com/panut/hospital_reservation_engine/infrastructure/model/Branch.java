package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.infrastructure.model.hospital.Hospital;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "branches")
@Getter
public class Branch {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "branch_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID branchId;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hospital_id", nullable = false)
    private Hospital hospital;

    @NotBlank
    @Length(max = 100)
    @Column(name = "name", nullable = false, unique = true)
    private String name;

    @NotBlank
    @Length(max = 400)
    @Column(name = "address", nullable = false, unique = true)
    private String address;

    protected Branch() {

    }

    @Builder
    public Branch(Hospital hospital,
                  String name,
                  String address) {
        this.hospital = hospital;
        this.name = name;
        this.hospital = hospital;
    }

}
