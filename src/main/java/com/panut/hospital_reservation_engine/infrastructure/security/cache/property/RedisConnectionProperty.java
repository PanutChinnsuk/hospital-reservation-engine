package com.panut.hospital_reservation_engine.infrastructure.security.cache.property;

import io.lettuce.core.RedisURI;
import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "spring.data.redis")
@Data
public class RedisConnectionProperty {
    private String host;
    private int port;


    public RedisURI getDefaultConnectionURI() {
        return RedisURI.builder()
                .withHost(host)
                .withPort(port)
                .build();
    }
}
