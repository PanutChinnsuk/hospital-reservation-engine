package com.panut.hospital_reservation_engine.model;

import com.panut.hospital_reservation_engine.TestConfig;
import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.core.model.statuslist.user.UserStatusEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.TwoFactorCode;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUser;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUserSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

@Component
public class Sessions {
    @Autowired
    private TestConfig testConfig;

    public CachedUserSession getCachedUserSessionTest() {
        CachedUser cachedUser = testConfig.getTestUser().toCachedUser();

        CachedUserSession cachedUserSession = new CachedUserSession(
                0L, UUID.randomUUID(), cachedUser, LocalDateTime.now().plus(
                15, ChronoUnit.MINUTES
        ), false, TestConfig.TEST_USER_CLIENT_ADDRESS
        );


        return cachedUserSession;
    }

    public UserSession getUserSessionTest() {
        UserSession userSession = UserSession.builder()
                .user(testConfig.getTestUser())
                .clientAddress(TestConfig.TEST_USER_CLIENT_ADDRESS)
                .expiresAt(LocalDateTime.now().plus(15, ChronoUnit.MINUTES))
                .build();


        return userSession;
    }

    public TwoFactorCode getTwoFactorCodeTest(String code,
                                                     TwoFactorTypeEnum twoFactorTypeEnum) {
        return TwoFactorCode.builder()
                .code(code)
                .twoFactorTypeEnum(twoFactorTypeEnum)
                .build();
    }


    public TwoFactorSession getTwoFactorSessionTest(User user,
                                                           TwoFactorTypeEnum twoFactorTypeEnum,
                                                           UUID userSessionIndividualKey) {


        TwoFactorSession twoFactorSession = TwoFactorSession.builder()
                .user(user)
                .twoFactorCode(getTwoFactorCodeTest("code", twoFactorTypeEnum))
                .userSessionJwtIndividualKey(userSessionIndividualKey)
                .clientAddress(TestConfig.TEST_USER_CLIENT_ADDRESS)
                .expiresAt(LocalDateTime.now().plus(15, ChronoUnit.MINUTES))
                .build();


        return twoFactorSession;
    }
}
