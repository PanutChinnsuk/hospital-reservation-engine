package com.panut.hospital_reservation_engine.infrastructure.security.cache.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "cache.redis.keys")
@Data
public class RedisCacheKeys {
    private String healthCheckKey;

}
