package com.panut.hospital_reservation_engine.infrastructure.repository;


import com.panut.hospital_reservation_engine.infrastructure.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface PatientRepository extends
        JpaRepository<Patient, UUID> {




    @Query("SELECT CASE WHEN EXISTS(SELECT p FROM Patient p" +
            " WHERE p.user.userId = :userId) THEN TRUE ELSE FALSE END")
    boolean alreadyExistsByUser(@Param("userId") UUID userId);
}
