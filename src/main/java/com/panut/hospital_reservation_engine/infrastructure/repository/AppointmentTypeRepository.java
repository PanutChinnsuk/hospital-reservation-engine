package com.panut.hospital_reservation_engine.infrastructure.repository;


import com.panut.hospital_reservation_engine.infrastructure.model.AppointmentType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AppointmentTypeRepository extends
        JpaRepository<AppointmentType, UUID> {
}
