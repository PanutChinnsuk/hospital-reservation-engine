package com.panut.hospital_reservation_engine.integration.manualtesting.ratelimit.fail;

import com.panut.hospital_reservation_engine.core.cache.RateLimitingKeyIdentifier;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.health.RedisHealthStatus;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.DistributedBucketConfigurationBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.distributed.DistributedRateLimitingService;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;

@Disabled("Required no connections on local pc to any redis server.")
public class RedisRateLimitCacheFailedTest implements IntegrationDevTest {


    @Autowired
    private DistributedRateLimitingService distributedRateLimitingService;

    @Autowired
    private DistributedBucketConfigurationBuilder distributedBucketConfigurationBuilder;

    @AfterEach
    void after() {
        Assertions.assertTrue(RedisHealthStatus.isDown());
    }

    @Test
    void testRedisDownCache() {


        Assertions.assertFalse(
                distributedRateLimitingService.rateLimit("key",
                        RateLimitingKeyIdentifier.API,
                        distributedBucketConfigurationBuilder.getApiBucketConfiguration())
        );

    }
}
