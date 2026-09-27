package com.panut.hospital_reservation_engine.application.backend.patients.patient.impl;

import com.panut.hospital_reservation_engine.application.backend.patients.patient.query.PatientFinder;
import com.panut.hospital_reservation_engine.application.backend.patients.patient.validator.PatientDuplicateValidator;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.infrastructure.model.Patient;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.UUID;


@Service
@Slf4j
public class PatientUpdateServiceImpl {
    private final PatientDuplicateValidator patientDuplicateValidator;
    private final UserFinder userFinder;
    private final PatientFinder patientFinder;

    public PatientUpdateServiceImpl(PatientDuplicateValidator patientDuplicateValidator,
                                    UserFinder userFinder,
                                    PatientFinder patientFinder) {
        this.patientDuplicateValidator = patientDuplicateValidator;
        this.userFinder = userFinder;
        this.patientFinder = patientFinder;
    }





    public void setPatientUser(final String username,
                               final UUID patientId) {
        User user = userFinder.findGenericUser(username);
        patientDuplicateValidator.validateDuplicatePatientUser(user);
        Patient patient = patientFinder.findGeneric(patientId);

        patient.updateUser(user);
        log.info("Set user to patient.");
    }
}
