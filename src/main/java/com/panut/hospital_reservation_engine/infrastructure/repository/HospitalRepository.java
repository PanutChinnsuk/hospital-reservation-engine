package com.panut.hospital_reservation_engine.infrastructure.repository;


import com.panut.hospital_reservation_engine.infrastructure.model.hospital.Hospital;
import com.panut.hospital_reservation_engine.infrastructure.repository.querybody.HospitalAlreadyExistField;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface HospitalRepository extends
        JpaRepository<Hospital, UUID> {


    @Query("SELECT CASE" +
            " WHEN h.name = :name THEN com.panut.hospital_reservation_engine.infrastructure.repository.querybody.HospitalAlreadyExistField.NAME" +
            " WHEN h.registrationNumber = :registrationNumber THEN com.panut.hospital_reservation_engine.infrastructure.repository.querybody.HospitalAlreadyExistField.REGISTRATION_NUMBER" +
            " WHEN h.phone = :phone THEN com.panut.hospital_reservation_engine.infrastructure.repository.querybody.HospitalAlreadyExistField.PHONE" +
            " WHEN h.email = :email THEN com.panut.hospital_reservation_engine.infrastructure.repository.querybody.HospitalAlreadyExistField.EMAIL" +
            " ELSE com.panut.hospital_reservation_engine.infrastructure.repository.querybody.HospitalAlreadyExistField.NONE" +
            " END" +
            " FROM Hospital h" +
            " WHERE (:excludedId IS NULL OR h.hospitalId != :excludedId)" +
            " AND (h.name = :name" +
            " OR h.registrationNumber = :registrationNumber" +
            " OR h.phone = :phone" +
            " OR h.email = :email)")
    Optional<HospitalAlreadyExistField> alreadyExists(@Param("name") String name,
                           @Param("registrationNumber") String registrationNumber,
                           @Param("phone") String phone,
                           @Param("email") String email,
                                                      @Param("excludedId") UUID excludedId);
}
