package com.panut.hospital_reservation_engine.model;

import com.panut.hospital_reservation_engine.TestConfig;
import com.panut.hospital_reservation_engine.api.data.users.registration.UserRegistrationData;
import com.panut.hospital_reservation_engine.application.backend.users.user.email.service.UserEmailCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.application.backend.users.user.service.UserCreateService;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;


public class Users {


    public static User getTestUser() {

        User user = new User(TestConfig.TEST_USERNAME,
                TestConfig.TEST_USER_PASSWORD,
                TestConfig.TEST_USER_RECOVERY_PASSWORD,
                null);
        user.toTestUser(UUID.randomUUID());


        return user;
    }





}
