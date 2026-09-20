package com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.config;

import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.property.*;
import io.github.bucket4j.Bandwidth;
import io.github.bucket4j.BandwidthBuilder;
import io.github.bucket4j.Bucket;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class Bucket4JConfig {
    private final ApiRateLimitingConfig apiRateLimitingConfig;
    private final AuthRateLimitingConfig authRateLimitingConfig;
    private final SessionRefreshRateLimitingConfig sessionRefreshRateLimitingConfig;
    private final TwoFactorRateLimitingConfig twoFactorRateLimitingConfig;

    public Bucket4JConfig(ApiRateLimitingConfig apiRateLimitingConfig,
                          AuthRateLimitingConfig authRateLimitingConfig,
                          SessionRefreshRateLimitingConfig sessionRefreshRateLimitingConfig,
                          TwoFactorRateLimitingConfig twoFactorRateLimitingConfig) {
        this.apiRateLimitingConfig = apiRateLimitingConfig;
        this.authRateLimitingConfig = authRateLimitingConfig;
        this.sessionRefreshRateLimitingConfig = sessionRefreshRateLimitingConfig;
        this.twoFactorRateLimitingConfig = twoFactorRateLimitingConfig;
    }

    private final int TOKEN_PER_REFILL = 1;


    private Bandwidth bandwidth(RateLimitingConfig rateLimitingConfig) {
        return Bandwidth.builder()
                .capacity(rateLimitingConfig.getMaxPerUser())
                .refillGreedy(TOKEN_PER_REFILL, Duration.ofSeconds(
                        rateLimitingConfig.getRefillSeconds()
                ))
                .build();
    }


    public Bandwidth getAuth() {
        return bandwidth(authRateLimitingConfig);
    }

    public Bandwidth getApi() {
        return bandwidth(apiRateLimitingConfig);
    }

    public Bandwidth getSessionRefresh() {
        return bandwidth(sessionRefreshRateLimitingConfig);
    }

    public Bandwidth getTwoFactor() {
        return bandwidth(twoFactorRateLimitingConfig);
    }


}
