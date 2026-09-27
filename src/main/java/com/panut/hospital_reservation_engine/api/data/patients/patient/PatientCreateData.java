package com.panut.hospital_reservation_engine.api.data.patients.patient;

import com.panut.hospital_reservation_engine.core.model.infolist.common.BloodTypeEnum;
import com.panut.hospital_reservation_engine.core.model.infolist.common.GenderEnum;
import jakarta.annotation.Nullable;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class PatientCreateData {
    @Nullable
    private String patientUserAccountName;

    @NotNull
    private UUID hospitalId;

    @NotBlank
    private String firstName;

    @NotBlank
    private String lastName;

    @NotNull
    private LocalDate dateOfBirth;

    @NotNull
    private GenderEnum genderEnum;

    @NotNull
    private BloodTypeEnum bloodTypeEnum;

    @NotBlank
    private String address;

    @NotBlank
    private String emergencyContact;
}
