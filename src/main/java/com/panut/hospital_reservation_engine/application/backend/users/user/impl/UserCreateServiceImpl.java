package com.panut.hospital_reservation_engine.application.backend.users.user.impl;

import com.panut.hospital_reservation_engine.api.data.users.registration.UserRegistrationData;
import com.panut.hospital_reservation_engine.application.backend.users.user.UserEntityManager;
import com.panut.hospital_reservation_engine.application.backend.users.user.service.UserCreateService;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class UserCreateServiceImpl implements UserCreateService {
    private final UserEntityManager userEntityManager;
    private final EncoderService encoderService;

    public UserCreateServiceImpl(UserEntityManager userEntityManager,
                                 EncoderService encoderService) {
        this.userEntityManager = userEntityManager;
        this.encoderService = encoderService;
    }


    @Override
    public User createUser(final UserRegistrationData data,
                           final UserEmail userEmail) {

        User user = userEntityManager.save(
                User.builder()
                        .username(data.getUsername())
                        .passwordHash(encoderService.toHashed(data.getPassword()))
                        .recoveryPasswordHash(encoderService.toHashed(data.getRecoveryPassword()))
                        .userEmail(userEmail)
                        .build()
        );


        log.info("Created user. (With hashed password)");
        return user;
    }
}
