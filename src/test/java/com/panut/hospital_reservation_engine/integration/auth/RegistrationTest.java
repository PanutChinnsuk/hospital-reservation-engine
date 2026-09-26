package com.panut.hospital_reservation_engine.integration.auth;


import com.panut.hospital_reservation_engine.TestConfig;
import com.panut.hospital_reservation_engine.api.data.users.registration.UserRegistrationData;
import com.panut.hospital_reservation_engine.application.backend.authentication.service.UserRegistrationService;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class RegistrationTest implements IntegrationDevTest {
    @Autowired
    private UserRegistrationService userRegistrationService;


    @Test
    public void testUsernameAndEmailAlreadyExists() {
        UserRegistrationData data =
                new UserRegistrationData();
        data.setUsername("admin");
        data.setEmail("anyEmail@gmail.com");

        Assertions.assertThrows(BusinessException.class,
                () -> userRegistrationService.register(data,
                        TestConfig.TEST_USER_CLIENT_ADDRESS));

    }
}
