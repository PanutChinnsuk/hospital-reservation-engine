package com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.config;

import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.property.LettuceRedisClientProperty;
import org.springframework.boot.data.redis.autoconfigure.LettuceClientConfigurationBuilderCustomizer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.time.Duration;

@Configuration
public class LettuceConfig {
    private final LettuceRedisClientProperty lettuceRedisClientProperty;

    public LettuceConfig(LettuceRedisClientProperty lettuceRedisClientProperty) {
        this.lettuceRedisClientProperty = lettuceRedisClientProperty;
    }

    @Bean
    public LettuceClientConfigurationBuilderCustomizer customizer() {

        return a ->
                a.commandTimeout(Duration.ofSeconds(
                        lettuceRedisClientProperty.getCommandTimeoutSeconds()
                ));
    }





}
