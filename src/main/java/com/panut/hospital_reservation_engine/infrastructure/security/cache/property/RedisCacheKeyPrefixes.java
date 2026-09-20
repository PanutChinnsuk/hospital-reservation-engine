package com.panut.hospital_reservation_engine.infrastructure.security.cache.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "cache.redis.keyprefixes")
@Data
public class RedisCacheKeyPrefixes {
    private String userSessionPrefix;
    private String userPrefix;
    private String jwtBlacklistPrefix;
}
