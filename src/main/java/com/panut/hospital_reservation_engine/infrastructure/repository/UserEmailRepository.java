package com.panut.hospital_reservation_engine.infrastructure.repository;

import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UserEmailRepository extends JpaRepository<UserEmail, UUID> {



    boolean existsByEmail(String email);
}
