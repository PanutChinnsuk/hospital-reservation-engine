package com.panut.hospital_reservation_engine;

import com.panut.hospital_reservation_engine.api.data.users.registration.UserRegistrationData;
import com.panut.hospital_reservation_engine.application.backend.users.user.email.service.UserEmailCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.user.impl.UserCreateServiceImpl;
import com.panut.hospital_reservation_engine.infrastructure.exception.Forbidden;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRepository;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Transactional(propagation = Propagation.REQUIRES_NEW)
@Component
public class FixtureSetup {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    private UserCreateServiceImpl userCreateService;

    @Autowired
    private UserEmailCreateService userEmailCreateService;



    public void set() {
        User user = userRepository.findByUsernameForAuthentication(TestConfig.TEST_USERNAME)
                .orElse(null);

        if (user != null) {
            TestConfig.setTestConfig(user);

            return;
        }

        UserRegistrationData data = new UserRegistrationData();
        data.setRecoveryPassword(TestConfig.TEST_USER_RECOVERY_PASSWORD);
        data.setUsername(TestConfig.TEST_USERNAME);
        data.setPassword(TestConfig.TEST_USER_PASSWORD);
        data.setEmail(TestConfig.TEST_USER_EMAIL);

        UserEmail userEmail = userEmailCreateService
                .createUserEmail(data.getEmail());

        user = userCreateService.createUser(
                data, userEmail);



        TestConfig.setTestConfig(user);
    }
}
