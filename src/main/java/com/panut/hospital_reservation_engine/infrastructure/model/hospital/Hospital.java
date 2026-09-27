package com.panut.hospital_reservation_engine.infrastructure.model.hospital;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import lombok.Builder;
import lombok.Getter;
import org.hibernate.validator.constraints.Length;

import java.util.UUID;

@Entity
@Table(name = "hospitals")
@Getter
public class Hospital implements HospitalData{
    @Version
    @Column(name = "version", nullable = false)
    private Long version;

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(name = "hospital_id", updatable = false)
    private UUID hospitalId;



    @NotBlank
    @Length(max = 140)
    @Column(name = "name", nullable = false, unique = false)
    private String name;

    @NotBlank
    @Length(max = 90)
    @Column(name = "registration_number", nullable = false, unique = false)
    private String registrationNumber;

    @NotBlank
    @Length(max = 40)
    @Column(name = "phone", nullable = false, unique = false)
    private String phone;

    @NotBlank
    @Length(max = 100)
    @Column(name = "email", nullable = false, unique = false)
    private String email;


    @NotBlank
    @Length(max = 400)
    @Column(name = "address", nullable = false)
    private String address;

    protected Hospital() {

    }

    @Builder
    public Hospital(String name,
                    String registrationNumber,
                    String phone,
                    String email,
                    String address) {
        this.name = name;
        this.registrationNumber = registrationNumber;
        this.phone = phone;
        this.email = email;
        this.address = address;

    }


}
