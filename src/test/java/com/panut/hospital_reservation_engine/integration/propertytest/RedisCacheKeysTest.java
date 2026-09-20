package com.panut.hospital_reservation_engine.integration.propertytest;

import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.property.RedisCacheKeys;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class RedisCacheKeysTest implements IntegrationDevTest {
    @Autowired
    private RedisCacheKeys redisCacheKeys;



    @Test
    void validProperty() {
        Assertions.assertNotNull(redisCacheKeys.getHealthCheckKey());


    }
}
