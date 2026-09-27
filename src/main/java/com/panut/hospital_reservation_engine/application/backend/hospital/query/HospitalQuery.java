package com.panut.hospital_reservation_engine.application.backend.hospital.query;

import com.panut.hospital_reservation_engine.infrastructure.repository.HospitalRepository;
import com.panut.hospital_reservation_engine.infrastructure.repository.querybody.HospitalAlreadyExistField;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class HospitalQuery {
    private final HospitalRepository hospitalRepository;

    public HospitalQuery(HospitalRepository hospitalRepository) {
        this.hospitalRepository = hospitalRepository;
    }


    public HospitalAlreadyExistField getHospitalAlreadyExistsField(final String name,
                                                                   final String registrationNumber,
                                                                   final String phone,
                                                                   final String email) {
        return hospitalRepository.alreadyExists(name, registrationNumber,
                phone, email, null).orElse(HospitalAlreadyExistField.NONE);
    }

    public HospitalAlreadyExistField getHospitalAlreadyExistsField(final String name,
                                                                   final String registrationNumber,
                                                                   final String phone,
                                                                   final String email,
                                                                   final UUID excludedId) {
        return hospitalRepository.alreadyExists(name, registrationNumber,
                phone, email, excludedId).orElse(HospitalAlreadyExistField.NONE);
    }
}
