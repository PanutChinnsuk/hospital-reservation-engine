package com.panut.hospital_reservation_engine.integration.manualtesting.cache;

import com.panut.hospital_reservation_engine.infrastructure.exception.Forbidden;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.health.RedisHealthStatus;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUser;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service.RedisJwtBlacklistCachingService;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service.RedisUserAuthorityCachingService;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;



@Disabled("Required established connection on local pc to any redis server.")
public class RedisJwtBlacklistSuccessTest implements IntegrationDevTest {
    @Autowired
    private RedisJwtBlacklistCachingService redisJwtBlacklistCachingService;


    public static void assertRedisStatusUp() {
        Assertions.assertTrue(RedisHealthStatus.isUp());
    }



    @AfterEach
    void after() {
        assertRedisStatusUp();
    }


    @Test
    public void testGetJwtAfterBlacklistAndExist() throws Exception {
        String jwtIndividualKey = "oksfrskfo25";
        redisJwtBlacklistCachingService.put(jwtIndividualKey);

        Assertions.assertNotNull(redisJwtBlacklistCachingService.get(jwtIndividualKey));


    }




}
