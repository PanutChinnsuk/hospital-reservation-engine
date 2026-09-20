package com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.property;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "system.redis.lettuce")
@Data
public class LettuceRedisClientProperty {
    private int commandTimeoutSeconds;


}
