package com.panut.hospital_reservation_engine.integration.propertytest;

import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.property.RateLimitingCacheKeyPrefixes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class RateLimitingCacheKeyPrefixesTest implements IntegrationDevTest {
    @Autowired
    private RateLimitingCacheKeyPrefixes rateLimitingCacheKeyPrefixes;



    @Test
    void validProperty() {
        Assertions.assertNotNull(rateLimitingCacheKeyPrefixes.getApiRateLimitingPrefix());
        Assertions.assertNotNull(rateLimitingCacheKeyPrefixes.getRateLimitingPrefix());
        Assertions.assertNotNull(rateLimitingCacheKeyPrefixes.getAuthRateLimitingPrefix());
        Assertions.assertNotNull(rateLimitingCacheKeyPrefixes.getSessionRefreshRateLimitingPrefix());
        Assertions.assertNotNull(rateLimitingCacheKeyPrefixes.getTwoFactorRateLimitingPrefix());
    }
}
