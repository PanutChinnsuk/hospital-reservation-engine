package com.panut.hospital_reservation_engine.api.data.hospital;

import com.panut.hospital_reservation_engine.infrastructure.model.hospital.HospitalData;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class HospitalCreateData implements HospitalData {
    @NotBlank
    private String name;

    @NotBlank
    private String registrationNumber;

    @NotBlank
    private String phone;

    @NotBlank
    private String email;

    @NotBlank
    private String address;
}
