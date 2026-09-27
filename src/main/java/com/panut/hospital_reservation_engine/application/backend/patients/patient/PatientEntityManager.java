package com.panut.hospital_reservation_engine.application.backend.patients.patient;

import com.panut.hospital_reservation_engine.infrastructure.model.Patient;
import com.panut.hospital_reservation_engine.infrastructure.repository.PatientRepository;
import org.springframework.stereotype.Component;

@Component
public class PatientEntityManager {
    private final PatientRepository patientRepository;


    public PatientEntityManager(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }


    public Patient save(final Patient patient) {
        return patientRepository.save(patient);
    }
}
