package com.panut.hospital_reservation_engine.infrastructure.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.validator.constraints.Length;

import java.util.Set;
import java.util.UUID;

@Entity
@Table(name = "staff")
@DynamicUpdate
@DynamicInsert
@Getter
public class Staff {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "staff_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID staff_id;

    @NotNull
    @OneToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "user_id", nullable = false, updatable = false, unique = false)
    private User user;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "department_id", nullable = false)
    private Department department;

    @NotBlank
    @Length(max = 90)
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @NotBlank
    @Length(max = 90)
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @NotBlank
    @Length(max = 90)
    @Column(name = "license_number", nullable = false)
    private String licenseNumber;

    @OneToMany(mappedBy = "staff",fetch = FetchType.LAZY)
    private Set<StaffRole> staffRoles;

    protected Staff() {


    }

    @Builder
    public Staff(User user,
                 Department department,
                 String firstName,
                 String lastName,
                 String licenseNumber) {
        this.user = user;
        this.department = department;
        this.firstName = firstName;
        this.lastName = lastName;
        this.licenseNumber = licenseNumber;
    }



}
