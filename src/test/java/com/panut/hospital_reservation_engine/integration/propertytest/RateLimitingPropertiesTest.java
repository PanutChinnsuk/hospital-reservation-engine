package com.panut.hospital_reservation_engine.integration.propertytest;

import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.asserts.AboveZero;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.property.*;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.Arrays;

public class RateLimitingPropertiesTest implements IntegrationDevTest {
    @Autowired
    private ApiRateLimitingConfig apiRateLimitingConfig;

    @Autowired
    private AuthRateLimitingConfig authRateLimitingConfig;

    @Autowired
    private SessionRefreshRateLimitingConfig sessionRefreshRateLimitingConfig;

    @Autowired
    private TwoFactorRateLimitingConfig twoFactorRateLimitingConfig;


    private boolean valid(RateLimitingConfig... rateLimitingConfig) {
        return Arrays.stream(rateLimitingConfig).allMatch(config ->
                AboveZero.of(config.getMaxPerUser(), config.getRefillSeconds()));
    }


    @Test
    void validProperty() {
        Assertions.assertNotNull(apiRateLimitingConfig);
        Assertions.assertNotNull(authRateLimitingConfig);
        Assertions.assertNotNull(sessionRefreshRateLimitingConfig);
        Assertions.assertNotNull(twoFactorRateLimitingConfig);


        Assertions.assertTrue(
                valid(apiRateLimitingConfig,
                        authRateLimitingConfig,
                        sessionRefreshRateLimitingConfig,
                        twoFactorRateLimitingConfig)
        );
    }
}
