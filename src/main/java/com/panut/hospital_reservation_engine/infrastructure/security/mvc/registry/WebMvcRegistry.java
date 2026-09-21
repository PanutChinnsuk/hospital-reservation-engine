package com.panut.hospital_reservation_engine.infrastructure.security.mvc.registry;

import com.panut.hospital_reservation_engine.infrastructure.security.interceptor.ApiRateLimitInterceptor;
import com.panut.hospital_reservation_engine.infrastructure.security.interceptor.AuthRateLimitInterceptor;
import com.panut.hospital_reservation_engine.infrastructure.security.interceptor.AuthenticatedTwoFactorRateLimitInterceptor;
import com.panut.hospital_reservation_engine.infrastructure.security.interceptor.UnauthenticatedTwoFactorRateLimitInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcRegistry implements WebMvcConfigurer {
    private final ApiRateLimitInterceptor apiRateLimitInterceptor;
    private final AuthRateLimitInterceptor authRateLimitInterceptor;
    private final AuthenticatedTwoFactorRateLimitInterceptor authenticatedTwoFactorRateLimitInterceptor;
    private final UnauthenticatedTwoFactorRateLimitInterceptor unauthenticatedTwoFactorRateLimitInterceptor;

    public WebMvcRegistry(ApiRateLimitInterceptor apiRateLimitInterceptor,
                          AuthRateLimitInterceptor authRateLimitInterceptor,
                          AuthenticatedTwoFactorRateLimitInterceptor authenticatedTwoFactorRateLimitInterceptor,
                          UnauthenticatedTwoFactorRateLimitInterceptor unauthenticatedTwoFactorRateLimitInterceptor) {
        this.apiRateLimitInterceptor = apiRateLimitInterceptor;
        this.authRateLimitInterceptor = authRateLimitInterceptor;
        this.authenticatedTwoFactorRateLimitInterceptor = authenticatedTwoFactorRateLimitInterceptor;
        this.unauthenticatedTwoFactorRateLimitInterceptor = unauthenticatedTwoFactorRateLimitInterceptor;
    }

    public static final String globalApiStarterPath = "/api/**";
    public static final String globalTwoFactorPath = "/api/2fa/verify";

    public static final String loginPath = "/auth/login";
    public static final String loginTwoFactorPath = "/auth/login/verify-2fa";

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(apiRateLimitInterceptor).addPathPatterns(
                globalApiStarterPath
        );

        registry.addInterceptor(authRateLimitInterceptor).addPathPatterns(loginPath);
        registry.addInterceptor(unauthenticatedTwoFactorRateLimitInterceptor)
                .addPathPatterns(loginTwoFactorPath);
        registry.addInterceptor(authenticatedTwoFactorRateLimitInterceptor)
                .addPathPatterns(globalTwoFactorPath);
    }
}
