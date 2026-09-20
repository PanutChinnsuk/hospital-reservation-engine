package com.panut.hospital_reservation_engine.integration.propertytest;

import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.asserts.AboveZero;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.property.LettuceRedisClientProperty;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;


public class LettuceRedisClientPropertyTest implements IntegrationDevTest {
    @Autowired
    private LettuceRedisClientProperty lettuceRedisClientProperty;



    @Test
    void validProperty() {
        Assertions.assertTrue(AboveZero.of(lettuceRedisClientProperty
                .getCommandTimeoutSeconds()));



    }
}
