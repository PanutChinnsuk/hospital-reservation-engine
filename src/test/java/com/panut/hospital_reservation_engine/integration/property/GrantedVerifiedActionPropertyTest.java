package com.panut.hospital_reservation_engine.integration.property;

import com.panut.hospital_reservation_engine.application.property.GrantedVerifiedActionProperty;
import com.panut.hospital_reservation_engine.asserts.AboveZero;
import com.panut.hospital_reservation_engine.infrastructure.hibernate.property.HibernateProperty;
import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;


public class GrantedVerifiedActionPropertyTest implements IntegrationDevTest {
    @Autowired
    private GrantedVerifiedActionProperty grantedVerifiedActionProperty;



    @Test
    void validProperty() {
        Assertions.assertTrue(AboveZero
                .of(grantedVerifiedActionProperty.getLifeTimeSeconds()));
    }
}
