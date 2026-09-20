package com.panut.hospital_reservation_engine.infrastructure.security.interceptor;

import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.core.cache.RateLimitingKeyIdentifier;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.BucketBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.DistributedBucketConfigurationBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.caffeine.CaffeineRateLimitingService;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.distributed.DistributedRateLimitingService;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.BucketConfiguration;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.UUID;
import java.util.function.Supplier;

@Component
@Slf4j
public class ApiRateLimitInterceptor implements HandlerInterceptor {
    private final CaffeineRateLimitingService caffeineRateLimitingService;
    private final BucketBuilder bucketBuilder;
    private final DistributedBucketConfigurationBuilder distributedBucketConfigurationBuilder;
    private final DistributedRateLimitingService distributedRateLimitingService;

    public ApiRateLimitInterceptor(CaffeineRateLimitingService caffeineRateLimitingService,
                                   BucketBuilder bucketBuilder,
                                   DistributedBucketConfigurationBuilder distributedBucketConfigurationBuilder,
                                   DistributedRateLimitingService distributedRateLimitingService) {
        this.caffeineRateLimitingService = caffeineRateLimitingService;
        this.bucketBuilder = bucketBuilder;
        this.distributedBucketConfigurationBuilder = distributedBucketConfigurationBuilder;
        this.distributedRateLimitingService = distributedRateLimitingService;
    }

    private final RateLimitingKeyIdentifier identifier = RateLimitingKeyIdentifier.API;



    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        UUID userId = CurrentUser.getCurrentUser().getUserId();
        boolean success = distributedRateLimitingService.rateLimit(userId,
                identifier,
                distributedBucketConfigurationBuilder.getApiBucketConfiguration());


        
        if (success) {
            log.info("Successfully rate limit via distributed service.");
            return success;
        }
        log.info("Failed to rate limit via distributed service," +
                " fall back to in server memory rate limiting.");

        Bucket blueprint = bucketBuilder.apiBucket();

        caffeineRateLimitingService.rateLimit(userId,
                identifier,
                blueprint);


        return true;
    }
}
