package com.panut.hospital_reservation_engine.integration.propertytest;

import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.property.SecretKeyProperty;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class SecretKeyPropertyTest implements IntegrationDevTest {
    @Autowired
    private SecretKeyProperty secretKeyProperty;



    @Test
    void validProperty() {
        Assertions.assertNotNull(secretKeyProperty.getApiKey());


    }
}
