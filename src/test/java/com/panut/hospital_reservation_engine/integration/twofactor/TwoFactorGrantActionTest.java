package com.panut.hospital_reservation_engine.integration.twofactor;

import com.panut.hospital_reservation_engine.TestConfig;
import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorVerificationData;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.TwoFactorRequestService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.code.TwoFactorCodeGenerator;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.service.TwoFactorVerificationService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.GrantedVerifiedAction;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.model.JwtTokens;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

import static org.mockito.Mockito.doAnswer;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.when;

@Transactional
public class TwoFactorGrantActionTest implements IntegrationDevTest {
    @Autowired
    private TwoFactorVerificationService twoFactorVerificationService;

    @Autowired
    private TwoFactorRequestService twoFactorRequestService;

    @Autowired
    private JwtTokens jwtTokens;

    @Autowired
    private TestConfig testConfig;

    @MockitoSpyBean
    private TwoFactorCodeGenerator twoFactorCodeGenerator;

    @Test
    public void verifyAndGetGrantedAction() {
        TwoFactorTypeEnum twoFactorTypeEnum = TwoFactorTypeEnum.PASSWORD_CHANGE;

        String userSessionJwt = jwtTokens.getUserAccessJwtTokenTest();
        UUID userId = testConfig.getTestUserId();

        AtomicReference<String> savedCode = new AtomicReference<>();

        doAnswer(i -> {
            Object value = i.callRealMethod();
            savedCode.set(value.toString());
            return value;
        }).when(twoFactorCodeGenerator).getRandomCode();


        String twoFactorToken = twoFactorRequestService
                .requestConfirmVerification(userId, TestConfig.TEST_USER_CLIENT_ADDRESS,
                        twoFactorTypeEnum, userSessionJwt).get(
                                TestConfig.TWO_FACTOR_TOKEN_MAP_KEY
                );



        TwoFactorVerificationData data = new TwoFactorVerificationData();
        data.setTwoFactorToken(twoFactorToken);
        data.setCode(savedCode.get());
        data.setClientAddress(TestConfig.TEST_USER_CLIENT_ADDRESS);

        GrantedVerifiedAction action = twoFactorVerificationService
                .verifyAndGrant(data, twoFactorTypeEnum, userSessionJwt);

        Assertions.assertNotNull(action);
        Assertions.assertTrue(action.getExpiresAt().isAfter(LocalDateTime.now()));
        Assertions.assertTrue(action.getAction().equals(twoFactorTypeEnum));

    }

}
