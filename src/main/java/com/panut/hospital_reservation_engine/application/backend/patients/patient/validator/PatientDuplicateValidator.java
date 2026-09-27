package com.panut.hospital_reservation_engine.application.backend.patients.patient.validator;

import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.repository.PatientRepository;
import org.springframework.stereotype.Component;

@Component
public class PatientDuplicateValidator {
    private final PatientRepository patientRepository;

    public PatientDuplicateValidator(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }



    public void validateDuplicatePatientUser(final User user) {
        if (user == null) return;

        if (patientRepository.alreadyExistsByUser(user.getUserId())) {
            throw new BusinessException("Patient already have user account.");
        }
    }
}
