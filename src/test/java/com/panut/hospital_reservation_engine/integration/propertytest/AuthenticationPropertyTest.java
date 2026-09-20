package com.panut.hospital_reservation_engine.integration.propertytest;

import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.application.property.AuthenticationProperty;
import com.panut.hospital_reservation_engine.asserts.AboveZero;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;


public class AuthenticationPropertyTest implements IntegrationDevTest {
    @Autowired
    private AuthenticationProperty authenticationProperty;



    @Test
    void validProperty() {
        Assertions.assertTrue(AboveZero.of(authenticationProperty.getMaxAttempts(),
                authenticationProperty.getAttemptThresholdMinutes()));



    }
}
