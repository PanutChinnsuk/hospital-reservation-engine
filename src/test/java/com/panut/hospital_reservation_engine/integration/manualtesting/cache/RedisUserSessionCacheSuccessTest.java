package com.panut.hospital_reservation_engine.integration.manualtesting.cache;

import com.panut.hospital_reservation_engine.core.model.statuslist.user.UserStatusEnum;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.health.RedisHealthStatus;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUser;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUserSession;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service.RedisJwtBlacklistCachingService;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service.RedisUserAuthorityCachingService;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service.RedisUserSessionCachingService;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.Set;
import java.util.UUID;


@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@Disabled("Required established connection on local pc to any redis server.")
public class RedisUserSessionCacheSuccessTest implements IntegrationDevTest {
    @Autowired
    private RedisUserSessionCachingService redisUserSessionCachingService;





    CachedUserSession cachedUserSession;
    CachedUser cachedUser;

    @BeforeAll
    void setUp() {
        cachedUser = new CachedUser(UUID.randomUUID(),
                UserStatusEnum.ACTIVE,
                List.of("ADMIN"));

        cachedUserSession = new CachedUserSession(
                0L, UUID.randomUUID(), cachedUser, LocalDateTime.now().plus(
                15, ChronoUnit.MINUTES
        ), false, "address"
        );
    }

    @AfterEach
    void after() {
        Assertions.assertTrue(RedisHealthStatus.isUp());
    }


    @Test
    @Order(1)
    public void testPutUserSessionAndExist() {
        CachedUserSession session =
                redisUserSessionCachingService.safePut(cachedUserSession);

        Assertions.assertNotNull(session);
    }

    @Test
    @Order(2)
    public void testGetNullDueToUnmatchedCachedVersion() {


        CachedUserSession session =
                redisUserSessionCachingService
                        .safeGet(cachedUserSession.getSessionId(), 999L);

        Assertions.assertNull(session);

    }

    @Test
    @Order(3)
    public void testGetUserSessionAndExist() {
        Assertions.assertNotNull(redisUserSessionCachingService
                .safeGet(cachedUserSession.getSessionId()));

    }

    @Test
    @Order(4)
    public void testGetNullAfterDelete() {
        redisUserSessionCachingService.safeDelete(
                Set.of(cachedUserSession.getSessionId())
        );

        Assertions.assertNull(redisUserSessionCachingService
                .safeGet(cachedUserSession.getSessionId()));

    }
}
