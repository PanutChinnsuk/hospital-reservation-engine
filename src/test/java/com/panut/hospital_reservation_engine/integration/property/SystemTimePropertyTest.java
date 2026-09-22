package com.panut.hospital_reservation_engine.integration.property;

import com.panut.hospital_reservation_engine.infrastructure.property.SystemTimeProperty;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

public class SystemTimePropertyTest implements IntegrationDevTest {
    @Autowired
    private SystemTimeProperty systemTimeProperty;



    @Test
    void validProperty() {
        Assertions.assertNotNull(systemTimeProperty.getSystemZoneOffset());


    }
}
