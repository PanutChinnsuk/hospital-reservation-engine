package com.panut.hospital_reservation_engine.application.backend.hospital.impl;

import com.panut.hospital_reservation_engine.api.data.hospital.HospitalCreateData;
import com.panut.hospital_reservation_engine.application.backend.hospital.HospitalEntityManager;
import com.panut.hospital_reservation_engine.application.backend.hospital.validator.HospitalDuplicateValidator;
import com.panut.hospital_reservation_engine.infrastructure.model.hospital.Hospital;
import com.panut.hospital_reservation_engine.infrastructure.model.hospital.HospitalData;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class HospitalCreateServiceImpl {
    private final HospitalDuplicateValidator hospitalDuplicateValidator;
    private final HospitalEntityManager hospitalEntityManager;

    public HospitalCreateServiceImpl(HospitalDuplicateValidator hospitalDuplicateValidator,
                                     HospitalEntityManager hospitalEntityManager) {
        this.hospitalDuplicateValidator = hospitalDuplicateValidator;
        this.hospitalEntityManager = hospitalEntityManager;
    }




    public Hospital createHospital(final HospitalCreateData data) {
        hospitalDuplicateValidator.validateDupilcates(data, null);

        Hospital hospital = hospitalEntityManager.save(
                Hospital.builder()
                        .name(data.getName())
                        .registrationNumber(data.getRegistrationNumber())
                        .phone(data.getPhone())
                        .email(data.getEmail())
                        .address(data.getAddress())
                        .build()
        );


        log.info("Created hospital.");
        return hospital;

    }
}
