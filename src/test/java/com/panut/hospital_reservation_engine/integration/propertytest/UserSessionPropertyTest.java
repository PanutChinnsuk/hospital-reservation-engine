package com.panut.hospital_reservation_engine.integration.propertytest;

import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.application.property.UserSessionProperty;
import com.panut.hospital_reservation_engine.asserts.AboveZero;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;


public class UserSessionPropertyTest implements IntegrationDevTest {
    @Autowired
    private UserSessionProperty userSessionProperty;



    @Test
    void validProperty() {
        Assertions.assertTrue(AboveZero.of(userSessionProperty.getLifeTimeMinutes(),
                userSessionProperty.getBatchRevokeLimit(),
                userSessionProperty.getRefreshThresholdMinutes(),
                userSessionProperty.getPendingDeleteCachedUserSessionLifeTimeDays()));



    }
}
