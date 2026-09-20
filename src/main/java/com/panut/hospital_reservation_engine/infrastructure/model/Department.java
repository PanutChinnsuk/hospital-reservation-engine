package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;


@Entity
@Table(name = "departments")
@Getter
@DynamicInsert
public class Department {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "department_id", columnDefinition = "BINARY(16)", updatable = false)
    private UUID departmentId;

    @NotBlank
    @Column(name = "name", nullable = false, unique = true)
    @Length(min = 3, max = 90)
    private String name;

    @NotBlank
    @Column(name = "code", nullable = false, unique = true, updatable = false)
    @Length(min = 3, max = 25)
    private String code;

    @NotBlank
    @Column(name = "description", nullable = false, unique = true, columnDefinition = "TEXT")
    @Length(max = 1000)
    private String description;


    protected Department() {

    }

    @Builder
    public Department(String name,
                      String code,
                      String description) {
        this.name = name;
        this.code = code;
        this.description = description;
    }
}
