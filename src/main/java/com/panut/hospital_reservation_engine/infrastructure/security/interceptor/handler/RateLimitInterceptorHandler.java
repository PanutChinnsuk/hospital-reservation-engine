package com.panut.hospital_reservation_engine.infrastructure.security.interceptor.handler;

import com.panut.hospital_reservation_engine.core.cache.RateLimitingKeyIdentifier;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.functionalinterface.MultiFunction;
import com.panut.hospital_reservation_engine.infrastructure.functionalinterface.VoidFunction;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.BucketBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.DistributedBucketConfigurationBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.caffeine.CaffeineRateLimitingService;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.distributed.DistributedRateLimitingService;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.BucketConfiguration;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.function.Function;
import java.util.function.Supplier;


@Component
@Slf4j
public final class RateLimitInterceptorHandler {
    private final CaffeineRateLimitingService caffeineRateLimitingService;
    private final DistributedRateLimitingService distributedRateLimitingService;

    public RateLimitInterceptorHandler(CaffeineRateLimitingService caffeineRateLimitingService,
                                   DistributedRateLimitingService distributedRateLimitingService) {
        this.caffeineRateLimitingService = caffeineRateLimitingService;
        this.distributedRateLimitingService = distributedRateLimitingService;
    }


    public boolean handle(UUID anyIdForKey,
                          RateLimitingKeyIdentifier identifier,
                          Bucket blueprint,
                          Supplier<BucketConfiguration> distributedBlueprint) {
        boolean success = distributedRateLimitingService.rateLimit(anyIdForKey,
                identifier,
                distributedBlueprint);

        if (success) {
            log.info("Successfully rate limit via distributed service. UUID key");
            return success;
        }
        log.info("Failed to rate limit via distributed service," +
                " fall back to in server memory rate limiting. UUID key");

        caffeineRateLimitingService.rateLimit(anyIdForKey,
                identifier,
                blueprint);

        return true;

    }

    public boolean handle(String anyForKey,
                          RateLimitingKeyIdentifier identifier,
                          Bucket blueprint,
                          Supplier<BucketConfiguration> distributedBlueprint) {
        boolean success = distributedRateLimitingService.rateLimit(anyForKey,
                identifier,
                distributedBlueprint);

        if (success) {
            log.info("Successfully rate limit via distributed service. String key");
            return success;
        }
        log.info("Failed to rate limit via distributed service," +
                " fall back to in server memory rate limiting. String key");

        caffeineRateLimitingService.rateLimit(anyForKey,
                identifier,
                blueprint);

        return true;

    }
}
