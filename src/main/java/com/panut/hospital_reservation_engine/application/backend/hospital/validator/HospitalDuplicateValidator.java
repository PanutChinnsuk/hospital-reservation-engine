package com.panut.hospital_reservation_engine.application.backend.hospital.validator;

import com.panut.hospital_reservation_engine.api.data.hospital.HospitalCreateData;
import com.panut.hospital_reservation_engine.application.backend.hospital.query.HospitalQuery;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.model.hospital.HospitalData;
import com.panut.hospital_reservation_engine.infrastructure.repository.querybody.HospitalAlreadyExistField;
import jakarta.annotation.Nullable;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class HospitalDuplicateValidator {
    private final HospitalQuery hospitalQuery;

    public HospitalDuplicateValidator(HospitalQuery hospitalQuery) {
        this.hospitalQuery = hospitalQuery;
    }



    public void validateDupilcates(final HospitalData data,
                                   @Nullable UUID excludedId) {
        HospitalAlreadyExistField field = hospitalQuery.getHospitalAlreadyExistsField(
                data.getName(),
                data.getRegistrationNumber(),
                data.getPhone(),
                data.getEmail(),
                excludedId
        );

        if (field.equals(HospitalAlreadyExistField.NAME))
            throw new BusinessException("Hospital name already exists.");
        if (field.equals(HospitalAlreadyExistField.REGISTRATION_NUMBER))
            throw new BusinessException("Hospital registration number already exists.");
        if (field.equals(HospitalAlreadyExistField.EMAIL))
            throw new BusinessException("Hospital email already exists.");
        if (field.equals(HospitalAlreadyExistField.PHONE))
            throw new BusinessException("Hospital phone already exists.");

    }
}
