package com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "system.ratelimiting.api")
@Data
public class ApiRateLimitingConfig implements RateLimitingConfig{
    private int maxPerUser;
    private int refillSeconds;
}
