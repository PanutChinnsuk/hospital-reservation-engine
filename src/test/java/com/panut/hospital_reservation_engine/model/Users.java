package com.panut.hospital_reservation_engine.model;

import com.panut.hospital_reservation_engine.api.data.users.registration.UserRegistrationData;
import com.panut.hospital_reservation_engine.application.backend.users.user.email.service.UserEmailCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.user.service.UserCreateService;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class Users {
    @Autowired
    private UserCreateService userCreateService;

    @Autowired
    private UserEmailCreateService userEmailCreateService;


    public static User getTestUser() {

        User user = new User("user1", "hashedP",
                null);
        user.toTestUser(UUID.randomUUID());


        return user;
    }



    public User getTestDbUser() {

        UserRegistrationData data = new UserRegistrationData();
        data.setUsername("username");
        data.setPassword("password");

        User user = userCreateService.createUser(
                data, getTestUserEmail());


        return user;
    }


    public UserEmail getTestUserEmail() {
        UserEmail userEmail = userEmailCreateService
                .createUserEmail("email25252@gmail.com");

        return userEmail;
    }



}
