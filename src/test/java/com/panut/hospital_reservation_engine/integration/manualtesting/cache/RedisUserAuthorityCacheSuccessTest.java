package com.panut.hospital_reservation_engine.integration.manualtesting.cache;

import com.panut.hospital_reservation_engine.core.model.statuslist.user.UserStatusEnum;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.health.RedisHealthStatus;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUser;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUserSession;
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
public class RedisUserAuthorityCacheSuccessTest implements IntegrationDevTest {
    @Autowired
    private RedisUserAuthorityCachingService redisUserAuthorityCachingService;


    public static void assertRedisStatusUp() {
        Assertions.assertTrue(RedisHealthStatus.isUp());
    }


    User user;


    @BeforeAll
    void setUp() {
        user = new User("user1", "hashedP",
                "skfo2o25@gmail.com", "20950252");
        user.toTestUser(UUID.randomUUID());
    }

    @AfterEach
    void after() {
        assertRedisStatusUp();
    }


    @Test
    @Order(1)
    public void testPutUserAndExist() {
        CachedUser cachedUser =
                redisUserAuthorityCachingService.safePut(user);

        Assertions.assertNotNull(cachedUser);


    }

    @Test
    @Order(2)
    public void testGetUserAndExist() {
        Assertions.assertNotNull(redisUserAuthorityCachingService
                .safeGet(user.getUserId()));

    }



}
