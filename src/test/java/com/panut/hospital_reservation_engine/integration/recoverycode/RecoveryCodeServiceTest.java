package com.panut.hospital_reservation_engine.integration.recoverycode;


import com.panut.hospital_reservation_engine.TestConfig;
import com.panut.hospital_reservation_engine.api.data.authentication.UserOneTimeRecoveryCodeData;
import com.panut.hospital_reservation_engine.api.data.authentication.UserOneTimeRecoveryCodeVerificationData;
import com.panut.hospital_reservation_engine.application.backend.users.recoverycode.impl.UserOneTimeRecoveryCodeServiceImpl;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.TwoFactorRequestService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserOneTimeRecoveryCode;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserOneTimeRecoveryCodeRepository;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Transactional
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class RecoveryCodeServiceTest implements IntegrationDevTest {


    @Autowired
    private UserOneTimeRecoveryCodeRepository userOneTimeRecoveryCodeRepository;

    @Autowired
    private UserOneTimeRecoveryCodeServiceImpl userOneTimeRecoveryCodeService;

    @Autowired
    private TwoFactorRequestService twoFactorRequestService;

    @Autowired
    private TestConfig testConfig;

    @Test
    @Order(1)
    public void testCreateAndOnlyOneUnrevoked() {
        UUID userId = testConfig.getTestUserId();
        userOneTimeRecoveryCodeService.createCode(userId);
        userOneTimeRecoveryCodeService.createCode(userId);

        Assertions.assertTrue(
                userOneTimeRecoveryCodeRepository
                        .findAllByUserId(userId)
                        .size() == 1
        );
    }


    @Test
    @Order(2)
    public void testConsume() {

        User user = testConfig.getTestUser();
        UUID userId = user.getUserId();
        UserOneTimeRecoveryCodeVerificationData data = new UserOneTimeRecoveryCodeVerificationData();

        String twoFactorToken = twoFactorRequestService.requestTwoFactorSession(user,
               TestConfig.TEST_USER_CLIENT_ADDRESS,
               TwoFactorTypeEnum.LOGIN_2FA).get(TestConfig.TWO_FACTOR_TOKEN_MAP_KEY);

        data.setClientAddress(TestConfig.TEST_USER_CLIENT_ADDRESS);
        data.setTwoFactorToken(twoFactorToken);

        UserOneTimeRecoveryCode code = userOneTimeRecoveryCodeService.createCode(
                user.getUserId()
        );

        UserOneTimeRecoveryCodeData recoveryCodeData = new UserOneTimeRecoveryCodeData();
        recoveryCodeData.setRecoveryCode(code.getCode());
        recoveryCodeData.setRecoveryPassword(TestConfig.TEST_USER_RECOVERY_PASSWORD);

        UserOneTimeRecoveryCode after =
                userOneTimeRecoveryCodeService.consume(userId, recoveryCodeData);



        Assertions.assertTrue(after.getRevoked());
    }

}
