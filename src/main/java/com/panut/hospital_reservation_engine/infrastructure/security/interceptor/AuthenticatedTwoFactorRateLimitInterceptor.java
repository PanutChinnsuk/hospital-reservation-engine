package com.panut.hospital_reservation_engine.infrastructure.security.interceptor;

import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.core.cache.RateLimitingKeyIdentifier;
import com.panut.hospital_reservation_engine.infrastructure.security.interceptor.handler.RateLimitInterceptorHandler;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.BucketBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.DistributedBucketConfigurationBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.util.UUID;

@Component
@Slf4j
public class AuthenticatedTwoFactorRateLimitInterceptor implements HandlerInterceptor {

    private final BucketBuilder bucketBuilder;
    private final DistributedBucketConfigurationBuilder distributedBucketConfigurationBuilder;
    private final RateLimitInterceptorHandler rateLimitInterceptorHandler;

    public AuthenticatedTwoFactorRateLimitInterceptor(BucketBuilder bucketBuilder,
                                                      DistributedBucketConfigurationBuilder distributedBucketConfigurationBuilder,
                                                      RateLimitInterceptorHandler rateLimitInterceptorHandler) {
        this.bucketBuilder = bucketBuilder;
        this.distributedBucketConfigurationBuilder = distributedBucketConfigurationBuilder;
        this.rateLimitInterceptorHandler = rateLimitInterceptorHandler;
    }

    private final RateLimitingKeyIdentifier identifier = RateLimitingKeyIdentifier.API;



    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {
        UUID userId = CurrentUser.getCurrentUser().getUserId();


        return rateLimitInterceptorHandler.handle(userId, identifier,
                bucketBuilder.twoFactorBucket(),
                distributedBucketConfigurationBuilder.getTwoFactorBucketConfiguration());
    }
}
