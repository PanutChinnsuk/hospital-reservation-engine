package com.panut.hospital_reservation_engine.integration.user;

import com.panut.hospital_reservation_engine.TestConfig;
import com.panut.hospital_reservation_engine.api.data.users.credentials.PasswordChangeData;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.TwoFactorRequestService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.grantedaction.service.GrantedVerifiedActionService;
import com.panut.hospital_reservation_engine.application.backend.users.user.impl.UserCredentialServiceImpl;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.infrastructure.exception.BusinessException;
import com.panut.hospital_reservation_engine.infrastructure.exception.Forbidden;
import com.panut.hospital_reservation_engine.infrastructure.model.GrantedVerifiedAction;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.repository.GrantedVerifiedActionRepository;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRepository;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.claims.JwtClaims;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.model.JwtTokens;
import com.panut.hospital_reservation_engine.model.PersistingUsers;
import com.panut.hospital_reservation_engine.model.Users;
import org.aspectj.lang.annotation.Aspect;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Transactional
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class UserPasswordChangeTest implements IntegrationDevTest {
    @Autowired
    private UserCredentialServiceImpl userCredentialService;

    @Autowired
    private TwoFactorRequestService twoFactorRequestService;

    @Autowired
    private EncoderService encoderService;

    @Autowired
    private JwtTokens jwtTokens;

    @Autowired
    private PersistingUsers persistingUsers;

    @Autowired
    private UserFinder userFinder;

    @Autowired
    private GrantedVerifiedActionRepository grantedVerifiedActionRepository;

    @Autowired
    private TestConfig testConfig;



    @Autowired
    private JwtClaims jwtClaims;



    private void createGrantedAction(String twoFactorToken,
                                     UUID userId,
                                     TwoFactorTypeEnum twoFactorTypeEnum) {
        User user = userFinder.findForTwoFactor(userId);

        UUID individualKey = JwtClaims
                .getIndividualKeyAsUUID(jwtClaims.getValidatedToken(twoFactorToken));

        GrantedVerifiedAction action = GrantedVerifiedAction
                .builder()
                .user(user)
                .jwtIndividualKey(individualKey)
                .expiresAt(LocalDateTime.now().plus(1, ChronoUnit.MINUTES))
                .action(twoFactorTypeEnum)
                .build();

        grantedVerifiedActionRepository.save(action);


    }


    public void test(UUID userId,
                     String newPassword) {
        TwoFactorTypeEnum twoFactorTypeEnum = TwoFactorTypeEnum.PASSWORD_CHANGE;


        String oldPassword = TestConfig.TEST_USER_PASSWORD;
        String confirmedOldPassword = TestConfig.TEST_USER_PASSWORD;

        String userAccessJwt = jwtTokens.getUserAccessJwtTokenTest();
        String tft = twoFactorRequestService.requestConfirmVerification(userId,
                TestConfig.TEST_USER_CLIENT_ADDRESS,
                twoFactorTypeEnum,
                userAccessJwt).get(TestConfig.TWO_FACTOR_TOKEN_MAP_KEY);

        createGrantedAction(tft, userId, twoFactorTypeEnum);



        PasswordChangeData data = new PasswordChangeData();
        data.setOldPassword(oldPassword);
        data.setConfirmedOldPassword(confirmedOldPassword);
        data.setNewPassword(newPassword);

        User after = userCredentialService.updateCredentialPassword(userId,
                tft, data);

        Assertions.assertTrue(
                encoderService.isRawEqualHashed(newPassword,
                        after.getPasswordHash())
        );
    }


    @Test
    @Order(1)
    public void changeUserPasswordWithUnverifiedEmail() {
        UUID userId = testConfig.getTestUserId();
        persistingUsers.unverifiedUserEmail(userId);
        test(userId, TestConfig.TEST_USER_NEW_PASSWORD);
    }

    @Test
    @Order(2)
    public void changeUserPasswordWithVerifiedEmail() {
        UUID userId = testConfig.getTestUserId();
        persistingUsers.verifiedUserEmail(userId);




        test(userId, TestConfig.TEST_USER_NEW_PASSWORD);
    }
}
