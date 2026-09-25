package com.panut.hospital_reservation_engine.integration.twofactor;

import com.panut.hospital_reservation_engine.TestConfig;
import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorVerificationData;
import com.panut.hospital_reservation_engine.api.data.users.registration.UserRegistrationData;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.TwoFactorRequestService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.code.TwoFactorCodeGenerator;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.session.service.TwoFactorVerificationService;
import com.panut.hospital_reservation_engine.application.backend.users.user.email.service.UserEmailCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.user.service.UserCreateService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.claims.JwtClaims;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.model.JwtTokens;
import com.panut.hospital_reservation_engine.model.Users;
import io.jsonwebtoken.Claims;
import org.junit.jupiter.api.*;
import org.mockito.invocation.InvocationOnMock;
import org.mockito.stubbing.Answer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.test.annotation.Rollback;
import org.springframework.test.context.bean.override.mockito.MockitoSpyBean;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

import static org.mockito.Mockito.doAnswer;
import static org.mockito.Mockito.when;

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Transactional
public class TwoFactorVerificationServiceTest implements IntegrationDevTest {
    @Autowired
    private TwoFactorVerificationService twoFactorVerificationService;

    @Autowired
    private TwoFactorRequestService twoFactorRequestService;

    @Autowired
    private JwtTokens jwtTokens;

    @Autowired
    private JwtClaims jwtClaims;

    @Autowired
    private UserCreateService userCreateService;

    @Autowired
    private UserEmailCreateService userEmailCreateService;

    @MockitoSpyBean
    private TwoFactorCodeGenerator twoFactorCodeGenerator;

    String A_userSessionJwtToken;
    String B_userSessionJwtToken;
    User user;

    @BeforeEach
    public void setUp() {
        A_userSessionJwtToken = jwtTokens.getUserAccessJwtTokenTest();
        B_userSessionJwtToken = jwtTokens.getUserAccessJwtTokenTest();

        UserEmail userEmail = userEmailCreateService.createUserEmail("email25252@gmail.com");
        UserRegistrationData data = new UserRegistrationData();
        data.setUsername("username");
        data.setPassword("password");
        data.setRecoveryPassword("password");

        user = userCreateService.createUser(
                data, userEmail);
    }


    private void userSessionOwner(String currentUserSessionJwtToken) {
        Claims validated = jwtClaims.getValidatedToken(A_userSessionJwtToken);
        UUID individualKey = JwtClaims.getIndividualKeyAsUUID(validated);



        AtomicReference<String> capturedCode = new AtomicReference<>();

        doAnswer(invocation -> {
            Object code = invocation.callRealMethod();
            capturedCode.set(code.toString());
            return code;
        }).when(twoFactorCodeGenerator).getRandomCode();




        String twoFactorToken = twoFactorRequestService.requestTwoFactorSession(user,
                        "clientAddress",
                        TwoFactorTypeEnum.EMAIL_VERIFICATION, individualKey)
                .get(TestConfig.TWO_FACTOR_TOKEN_MAP_KEY);


        Assertions.assertNotNull(twoFactorToken);



        TwoFactorVerificationData data = new TwoFactorVerificationData(twoFactorToken,
                "clientAddress", capturedCode.get());
        TwoFactorSession session = twoFactorVerificationService
                .verifyFromRequest(data, TwoFactorTypeEnum.EMAIL_VERIFICATION,
                currentUserSessionJwtToken);

        Assertions.assertTrue(session.getRevoked());
        Assertions.assertNotNull(session.getParsedToken());
    }

    @Test
    public void testVerifyingEmail() {
       userSessionOwner(A_userSessionJwtToken);
    }

    @Test
    public void testVerifyingEmailWithUnmatchedUserSessionJwt() {
        Assertions.assertThrows(BusinessException.class,
                () -> userSessionOwner(B_userSessionJwtToken));
    }



}
