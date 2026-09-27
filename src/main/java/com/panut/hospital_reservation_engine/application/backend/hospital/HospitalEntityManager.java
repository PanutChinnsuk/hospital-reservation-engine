package com.panut.hospital_reservation_engine.application.backend.hospital;

import com.panut.hospital_reservation_engine.infrastructure.model.hospital.Hospital;
import com.panut.hospital_reservation_engine.infrastructure.repository.HospitalRepository;
import org.springframework.stereotype.Component;

@Component
public class HospitalEntityManager {
    private final HospitalRepository hospitalRepository;

    public HospitalEntityManager(HospitalRepository hospitalRepository) {
        this.hospitalRepository = hospitalRepository;
    }

    public Hospital save(final Hospital hospital) {
        return hospitalRepository.save(hospital);
    }
}
