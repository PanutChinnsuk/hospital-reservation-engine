package com.panut.hospital_reservation_engine.integration.user;

import com.panut.hospital_reservation_engine.TestConfig;
import com.panut.hospital_reservation_engine.api.data.users.registration.UserRegistrationData;
import com.panut.hospital_reservation_engine.application.backend.authentication.impl.UserRegistrationServiceImpl;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.core.model.rolelist.user.UserRoleEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserRole;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRoleRepository;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;


@Transactional
public class UserRegistrationTest implements IntegrationDevTest {
    @Autowired
    private UserRegistrationServiceImpl userRegistrationService;

    @Autowired
    private UserFinder userFinder;


    @Autowired
    private UserRoleRepository userRoleRepository;


    @Test
    public void testRegisterAndHasDefaultRole() {
        UserRegistrationData data = new UserRegistrationData();

        String username = TestConfig.FAKE_USERNAME;

        data.setUsername(username);
        data.setPassword(TestConfig.FAKE_USER_PASSWORD);
        data.setRecoveryPassword(TestConfig.FAKE_USER_RECOVERY_PASSWORD);
        data.setEmail(TestConfig.FAKE_USER_EMAIL);


        userRegistrationService.register(data,
                TestConfig.TEST_USER_CLIENT_ADDRESS);
        User user = userFinder.findByUsernameForAuthentication(username);






        Assertions.assertTrue(userRoleRepository
                .alreadyExistForUser(user.getUserId(),
                        UserRoleEnum.Civilian));
    }
}
