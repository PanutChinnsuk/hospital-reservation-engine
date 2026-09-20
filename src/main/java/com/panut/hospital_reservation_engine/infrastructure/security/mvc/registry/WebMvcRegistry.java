package com.panut.hospital_reservation_engine.infrastructure.security.mvc.registry;

import com.panut.hospital_reservation_engine.infrastructure.security.interceptor.ApiRateLimitInterceptor;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;

@Configuration
public class WebMvcRegistry implements WebMvcConfigurer {
    private final ApiRateLimitInterceptor apiRateLimitInterceptor;

    public WebMvcRegistry(ApiRateLimitInterceptor apiRateLimitInterceptor) {
        this.apiRateLimitInterceptor = apiRateLimitInterceptor;
    }

    public static final String globalApiStarterPath = "/api/**";

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(apiRateLimitInterceptor).addPathPatterns(
                globalApiStarterPath
        );
    }
}
