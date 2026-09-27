package com.panut.hospital_reservation_engine.application.backend.patients.patient.impl;

import com.panut.hospital_reservation_engine.api.data.patients.patient.PatientCreateData;
import com.panut.hospital_reservation_engine.application.backend.hospital.query.HospitalFinder;
import com.panut.hospital_reservation_engine.application.backend.patients.patient.PatientEntityManager;
import com.panut.hospital_reservation_engine.application.backend.patients.patient.validator.PatientDuplicateValidator;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.infrastructure.model.Patient;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.hospital.Hospital;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PatientCreateServiceImpl {
    private final PatientDuplicateValidator patientDuplicateValidator;
    private final PatientEntityManager patientEntityManager;
    private final UserFinder userFinder;
    private final HospitalFinder hospitalFinder;

    public PatientCreateServiceImpl(PatientDuplicateValidator patientDuplicateValidator,
                                    PatientEntityManager patientEntityManager,
                                    UserFinder userFinder,
                                    HospitalFinder hospitalFinder) {
        this.patientDuplicateValidator = patientDuplicateValidator;
        this.patientEntityManager = patientEntityManager;
        this.userFinder = userFinder;
        this.hospitalFinder = hospitalFinder;
    }



    public Patient createPatient(final PatientCreateData data) {


        String patientUserAccountName = data.getPatientUserAccountName();
        User user = patientUserAccountName == null
                ? null
                : userFinder.findByUsernameForAuthentication(patientUserAccountName);
        patientDuplicateValidator
                .validateDuplicatePatientUser(user);


        Hospital hospital = hospitalFinder.findGenericHospital(data.getHospitalId());

        Patient patient = patientEntityManager.save(
                Patient.builder()
                        .user(user)
                        .firstName(data.getFirstName())
                        .lastName(data.getLastName())
                        .address(data.getAddress())
                        .bloodTypeEnum(data.getBloodTypeEnum())
                        .dateOfBirth(data.getDateOfBirth())
                        .hospital(hospital)
                        .genderEnum(data.getGenderEnum())
                        .emergencyContact(data.getEmergencyContact())
                        .build()
        );

        log.info("Created patient.");

        return patient;
    }
}
