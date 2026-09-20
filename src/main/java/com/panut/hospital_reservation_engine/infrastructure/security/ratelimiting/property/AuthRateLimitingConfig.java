package com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "system.ratelimiting.auth")
@Data
public class AuthRateLimitingConfig implements RateLimitingConfig{
    private int maxPerUser;
    private int refillSeconds;
}
