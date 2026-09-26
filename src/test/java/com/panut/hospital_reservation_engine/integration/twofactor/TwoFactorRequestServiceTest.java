package com.panut.hospital_reservation_engine.integration.twofactor;

import com.panut.hospital_reservation_engine.TestConfig;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.TwoFactorRequestService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.model.JwtTokens;
import com.panut.hospital_reservation_engine.model.Users;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.UUID;


public class TwoFactorRequestServiceTest implements IntegrationDevTest {
    @Autowired
    private TwoFactorRequestService twoFactorRequestService;




    @Test
    public void testUsingWrongTwoFactorType() {
        Assertions.assertThrows(BusinessException.class,
                () -> twoFactorRequestService.requestConfirmVerification(
                        UUID.randomUUID(), TestConfig.TEST_USER_CLIENT_ADDRESS,
                        TwoFactorTypeEnum.LOGIN_2FA,
                        "token"
                ));
    }
}
