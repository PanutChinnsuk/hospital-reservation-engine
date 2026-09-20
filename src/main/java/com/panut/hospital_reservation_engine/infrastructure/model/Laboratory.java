package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "laboratories")
@Getter
public class Laboratory {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "laboratory_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID laboratory_id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "branch_id", nullable = false)
    private Branch branch;

    @NotBlank
    @Length(max = 140)
    @Column(name = "name", nullable = false, unique = true)
    private String name;


    protected Laboratory() {

    }

    @Builder
    public Laboratory(Branch branch,
                      String name) {
        this.branch = branch;
        this.name = name;
    }
}
