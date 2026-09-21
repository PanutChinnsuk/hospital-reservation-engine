package com.panut.hospital_reservation_engine.infrastructure.security.interceptor;

import com.panut.hospital_reservation_engine.application.http.ServletRequestClientAddress;
import com.panut.hospital_reservation_engine.core.cache.RateLimitingKeyIdentifier;
import com.panut.hospital_reservation_engine.infrastructure.security.interceptor.handler.RateLimitInterceptorHandler;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenHeader;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.claims.JwtClaims;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.BucketBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.DistributedBucketConfigurationBuilder;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import java.time.ZoneId;

@Component
@Slf4j
public class UnauthenticatedTwoFactorRateLimitInterceptor implements HandlerInterceptor {

    private final BucketBuilder bucketBuilder;
    private final DistributedBucketConfigurationBuilder distributedBucketConfigurationBuilder;
    private final RateLimitInterceptorHandler rateLimitInterceptorHandler;
    private final JwtClaims jwtClaims;

    public UnauthenticatedTwoFactorRateLimitInterceptor(BucketBuilder bucketBuilder,
                                                        DistributedBucketConfigurationBuilder distributedBucketConfigurationBuilder,
                                                        RateLimitInterceptorHandler rateLimitInterceptorHandler,
                                                        JwtClaims jwtClaims) {
        this.bucketBuilder = bucketBuilder;
        this.distributedBucketConfigurationBuilder = distributedBucketConfigurationBuilder;
        this.rateLimitInterceptorHandler = rateLimitInterceptorHandler;
        this.jwtClaims = jwtClaims;
    }

    private final RateLimitingKeyIdentifier identifier = RateLimitingKeyIdentifier.TWO_FACTOR;



    @Override
    public boolean preHandle(HttpServletRequest request,
                             HttpServletResponse response,
                             Object handler) throws Exception {

        Claims validated = jwtClaims.getValidatedToken(JwtTokenHeader
                .getValidTwoFactorSessionIdentifier(request));

        System.out.println(validated.getExpiration().toInstant().atZone(ZoneId.systemDefault()));

        String key = JwtClaims.getIndividualKey(validated);
        log.info("Rate limit two factor. Unauthenticated. Key " + key);

        return rateLimitInterceptorHandler.handle(key, identifier,
                bucketBuilder.twoFactorBucket(),
                distributedBucketConfigurationBuilder.getTwoFactorBucketConfiguration());
    }
}
