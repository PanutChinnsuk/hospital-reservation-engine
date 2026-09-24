package com.panut.hospital_reservation_engine.model;

import com.panut.hospital_reservation_engine.TestConfig;
import com.panut.hospital_reservation_engine.api.data.users.registration.UserRegistrationData;
import com.panut.hospital_reservation_engine.application.backend.users.user.email.service.UserEmailCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.application.backend.users.user.service.UserCreateService;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Component
public class PersistingUsers {
    @Autowired
    private UserCreateService userCreateService;

    @Autowired
    private UserEmailCreateService userEmailCreateService;

    @Autowired
    private UserFinder userFinder;



    private UserEmail getUserEmail(UUID userId) {
        User user = userFinder.findForTwoFactor(userId);
        UserEmail userEmail = user.getUserEmail();

        return userEmail;
    }







    public void unverifiedUserEmail(UUID userId) {
       UserEmail userEmail = getUserEmail(userId);

        userEmail.changeEmail(userEmail.getEmail());
    }


    public void verifiedUserEmail(UUID userId) {
        getUserEmail(userId).verify();
    }

}
