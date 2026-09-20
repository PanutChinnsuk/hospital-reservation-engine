package com.panut.hospital_reservation_engine.integration.propertytest;

import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.application.property.TwoFactorSessionProperty;
import com.panut.hospital_reservation_engine.asserts.AboveZero;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;


public class TwoFactorSessionPropertyTest implements IntegrationDevTest {
    @Autowired
    private TwoFactorSessionProperty twoFactorSessionProperty;



    @Test
    void validProperty() {
        Assertions.assertTrue(AboveZero.of(twoFactorSessionProperty.getLifeTimeMinutes()));



    }
}
