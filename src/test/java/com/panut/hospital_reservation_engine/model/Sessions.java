package com.panut.hospital_reservation_engine.model;

import com.panut.hospital_reservation_engine.core.model.infolist.twofactor.TwoFactorTypeEnum;
import com.panut.hospital_reservation_engine.core.model.statuslist.user.UserStatusEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.TwoFactorCode;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUser;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUserSession;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.UUID;

public class Sessions {


    public static CachedUserSession getCachedUserSessionTest() {
        CachedUser cachedUser = new CachedUser(UUID.randomUUID(),
                UserStatusEnum.ACTIVE,
                List.of("ADMIN"));

        CachedUserSession cachedUserSession = new CachedUserSession(
                0L, UUID.randomUUID(), cachedUser, LocalDateTime.now().plus(
                15, ChronoUnit.MINUTES
        ), false, "address"
        );


        return cachedUserSession;
    }

    public static UserSession getUserSessionTest() {
        UserSession userSession = UserSession.builder()
                .user(Users.getTestUser())
                .clientAddress("clientAddress")
                .expiresAt(LocalDateTime.now().plus(15, ChronoUnit.MINUTES))
                .build();


        return userSession;
    }

    public static TwoFactorCode getTwoFactorCodeTest(String code,
                                                     TwoFactorTypeEnum twoFactorTypeEnum) {
        return TwoFactorCode.builder()
                .code(code)
                .twoFactorTypeEnum(twoFactorTypeEnum)
                .build();
    }


    public static TwoFactorSession getTwoFactorSessionTest(User user,
                                                           TwoFactorTypeEnum twoFactorTypeEnum,
                                                           UUID userSessionIndividualKey) {


        TwoFactorSession twoFactorSession = TwoFactorSession.builder()
                .user(user)
                .twoFactorCode(getTwoFactorCodeTest("code", twoFactorTypeEnum))
                .userSessionJwtIndividualKey(userSessionIndividualKey)
                .clientAddress("clientAddress")
                .expiresAt(LocalDateTime.now().plus(15, ChronoUnit.MINUTES))
                .build();


        return twoFactorSession;
    }
}
