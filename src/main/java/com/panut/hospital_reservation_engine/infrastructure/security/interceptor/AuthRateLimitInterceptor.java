package com.panut.hospital_reservation_engine.infrastructure.security.interceptor;

import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.core.cache.RateLimitingKeyIdentifier;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.BucketBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.caffeine.CaffeineRateLimitingService;
import io.github.bucket4j.Bucket;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.UUID;

@Component
public class AuthRateLimitInterceptor implements HandlerInterceptor {
    private final CaffeineRateLimitingService caffeineRateLimitingService;
    private final BucketBuilder bucketBuilder;

    public AuthRateLimitInterceptor(CaffeineRateLimitingService caffeineRateLimitingService,
                                   BucketBuilder bucketBuilder) {
        this.caffeineRateLimitingService = caffeineRateLimitingService;
        this.bucketBuilder = bucketBuilder;
    }

    private final RateLimitingKeyIdentifier identifier = RateLimitingKeyIdentifier.AUTH;


    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        UUID userId = CurrentUser.getCurrentUser().getUserId();
        Bucket blueprint = bucketBuilder.authBucket();

        caffeineRateLimitingService.rateLimit(userId,
                identifier,
                blueprint);


        return true;
    }
}
