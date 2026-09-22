package com.panut.hospital_reservation_engine.integration.manualtesting.cache.fail;

import com.panut.hospital_reservation_engine.infrastructure.exception.Unauthorized;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.health.RedisHealthStatus;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.blacklist.JwtTokenBlacklist;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

@Disabled("Required no connections on local pc to any redis server.")
public class RedisJwtBlacklistCacheFailedTest implements IntegrationDevTest {

    @Autowired
    private JwtTokenBlacklist jwtTokenBlacklist;

    @AfterEach
    void after() {
        Assertions.assertTrue(RedisHealthStatus.isDown());
    }

    @Test
    void testGetUnauthorizedAfterBlacklist() {

        String jwtIndividualKey = "hello";

        jwtTokenBlacklist.blacklist(jwtIndividualKey);

        Assertions.assertThrows(Unauthorized.class,
                () -> jwtTokenBlacklist.checkBlacklist(jwtIndividualKey));

    }
}
