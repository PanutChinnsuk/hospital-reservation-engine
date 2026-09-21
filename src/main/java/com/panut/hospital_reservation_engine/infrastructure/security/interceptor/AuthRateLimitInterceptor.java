package com.panut.hospital_reservation_engine.infrastructure.security.interceptor;

import com.panut.hospital_reservation_engine.application.http.ServletRequestClientAddress;
import com.panut.hospital_reservation_engine.core.cache.RateLimitingKeyIdentifier;
import com.panut.hospital_reservation_engine.infrastructure.exception.Forbidden;
import com.panut.hospital_reservation_engine.infrastructure.security.interceptor.handler.RateLimitInterceptorHandler;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.BucketBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.DistributedBucketConfigurationBuilder;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.jspecify.annotations.Nullable;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

@Component
@Slf4j
public class AuthRateLimitInterceptor implements HandlerInterceptor {

    private final BucketBuilder bucketBuilder;
    private final DistributedBucketConfigurationBuilder distributedBucketConfigurationBuilder;
    private final RateLimitInterceptorHandler rateLimitInterceptorHandler;

    public AuthRateLimitInterceptor(BucketBuilder bucketBuilder,
                                    DistributedBucketConfigurationBuilder distributedBucketConfigurationBuilder,
                                    RateLimitInterceptorHandler rateLimitInterceptorHandler) {
        this.bucketBuilder = bucketBuilder;
        this.distributedBucketConfigurationBuilder = distributedBucketConfigurationBuilder;
        this.rateLimitInterceptorHandler = rateLimitInterceptorHandler;
    }

    private final RateLimitingKeyIdentifier identifier = RateLimitingKeyIdentifier.AUTH;

    public static final String LOGIN_USERNAME_KEY_ATTRIBUTE = "LoginUsernameKey";


    @Override
    public void postHandle(HttpServletRequest request,
                           HttpServletResponse response,
                           Object handler,
                           @Nullable ModelAndView modelAndView) throws Exception {

        Object loginUsernameKey = request.getAttribute(LOGIN_USERNAME_KEY_ATTRIBUTE);


        if (loginUsernameKey == null) {
            throw new Forbidden("loginUsernameKey is null from servlet attribute." +
                    " attribute not set from the controller.");
        }

        String key = ServletRequestClientAddress
                .getRaw(request) + "_" + loginUsernameKey.toString();

        log.info("Successfully rate limit login. Key: " + key);

        rateLimitInterceptorHandler.handle(key, identifier,
                bucketBuilder.authBucket(),
                distributedBucketConfigurationBuilder.getAuthBucketConfiguration());
    }

}
