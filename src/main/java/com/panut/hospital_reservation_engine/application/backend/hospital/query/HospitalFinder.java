package com.panut.hospital_reservation_engine.application.backend.hospital.query;

import com.panut.hospital_reservation_engine.infrastructure.exception.NotFound;
import com.panut.hospital_reservation_engine.infrastructure.model.hospital.Hospital;
import com.panut.hospital_reservation_engine.infrastructure.repository.HospitalRepository;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class HospitalFinder {
    private final HospitalRepository hospitalRepository;

    public HospitalFinder(HospitalRepository hospitalRepository) {
        this.hospitalRepository = hospitalRepository;
    }



    public Hospital findGenericHospital(final UUID hospitalId) {
        return hospitalRepository.findById(hospitalId)
                .orElseThrow(() -> new NotFound("Hospital not found by id for generic purpose."));
    }
}
