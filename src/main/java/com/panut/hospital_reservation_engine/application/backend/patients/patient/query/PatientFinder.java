package com.panut.hospital_reservation_engine.application.backend.patients.patient.query;

import com.panut.hospital_reservation_engine.infrastructure.exception.NotFound;
import com.panut.hospital_reservation_engine.infrastructure.model.Patient;
import com.panut.hospital_reservation_engine.infrastructure.repository.PatientRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class PatientFinder {
    private final PatientRepository patientRepository;


    public PatientFinder(PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }



    public Patient findGeneric(final UUID patientId) {
        return patientRepository.findById(patientId)
                .orElseThrow(() -> new NotFound("Patient not found by id for generic purpose."));
    }
}
