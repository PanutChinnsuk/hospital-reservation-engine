package com.panut.hospital_reservation_engine.integration.ratelimit;

import com.panut.hospital_reservation_engine.core.cache.RateLimitingKeyIdentifier;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.caffeine.service.CaffeineRateLimitingCacheService;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.BucketBuilder;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import io.github.bucket4j.Bucket;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class CaffeineRateLimitCacheTest implements IntegrationDevTest {


    @Autowired
    private CaffeineRateLimitingCacheService caffeineRateLimitingCacheService;

    @Autowired
    private BucketBuilder bucketBuilder;

    @Test
    public void testCache() {
        Bucket bucket = bucketBuilder.apiBucket();

        String key = "key";
        RateLimitingKeyIdentifier identifier = RateLimitingKeyIdentifier.API;

        Bucket cached = caffeineRateLimitingCacheService.put(key, bucket,
                identifier);

        Assertions.assertNotNull(cached);
        Assertions.assertNotNull(caffeineRateLimitingCacheService.get(key,
                identifier));

    }
}
