package com.panut.hospital_reservation_engine.integration.propertytest;

import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.property.RedisCacheKeyPrefixes;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class RedisCacheKeyPrefixesTest implements IntegrationDevTest {
    @Autowired
    private RedisCacheKeyPrefixes redisCacheKeyPrefixes;



    @Test
    void validProperty() {
        Assertions.assertNotNull(redisCacheKeyPrefixes.getUserPrefix());
        Assertions.assertNotNull(redisCacheKeyPrefixes.getUserSessionPrefix());
        Assertions.assertNotNull(redisCacheKeyPrefixes.getJwtBlacklistPrefix());

    }
}
