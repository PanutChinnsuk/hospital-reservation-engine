package com.panut.hospital_reservation_engine.infrastructure.model;

import com.panut.hospital_reservation_engine.core.model.infolist.common.BloodTypeEnum;
import com.panut.hospital_reservation_engine.core.model.infolist.common.GenderEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.hospital.Hospital;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.annotations.DynamicInsert;
import org.hibernate.annotations.DynamicUpdate;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "patients")
@DynamicUpdate
@DynamicInsert
@Getter
public class Patient {
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "patient_id", updatable = false, columnDefinition = "BINARY(16)")
    private UUID patientId;


    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", unique = true)
    private User user;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "hospital_id", nullable = false)
    private Hospital hospital;

    @NotBlank
    @Length(max = 90)
    @Column(name = "first_name", nullable = false)
    private String firstName;

    @NotBlank
    @Length(max = 90)
    @Column(name = "last_name", nullable = false)
    private String lastName;

    @NotNull
    @Column(name = "date_of_birth", nullable = false)
    private LocalDate dateOfBirth;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "gender", nullable = false)
    private GenderEnum genderEnum;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "blood_type", nullable = false)
    private BloodTypeEnum bloodTypeEnum;

    @NotBlank
    @Length(max = 400)
    @Column(name = "address", nullable = false, columnDefinition = "TEXT")
    private String address;

    @NotBlank
    @Length(max = 190)
    @Column(name = "emergency_contact", nullable = false)
    private String emergencyContact;


    protected Patient() {

    }

    @Builder
    public Patient(User user,
                   Hospital hospital,
                   String firstName,
                   String lastName,
                   LocalDate dateOfBirth,
                   GenderEnum genderEnum,
                   BloodTypeEnum bloodTypeEnum,
                   String address,
                   String emergencyContact) {
        this.user = user;
        this.hospital = hospital;
        this.firstName = firstName;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.genderEnum = genderEnum;
        this.bloodTypeEnum = bloodTypeEnum;
        this.address = address;
        this.emergencyContact = emergencyContact;

    }


    public void updateUser(User user) {
        this.user = user;
    }
}
