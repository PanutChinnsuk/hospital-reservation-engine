package com.panut.hospital_reservation_engine.integration.propertytest;

import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.asserts.AboveZero;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.property.RedisConnectionProperty;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;


public class RedisConnectionPropertyTest implements IntegrationDevTest {
    @Autowired
    private RedisConnectionProperty redisConnectionProperty;



    @Test
    void validProperty() {
        Assertions.assertTrue(AboveZero.of(redisConnectionProperty.getPort()));
        Assertions.assertNotNull(redisConnectionProperty.getHost());

    }
}
