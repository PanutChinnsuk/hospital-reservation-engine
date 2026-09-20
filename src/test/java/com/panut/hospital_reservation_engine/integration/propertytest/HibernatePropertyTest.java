package com.panut.hospital_reservation_engine.integration.propertytest;

import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import com.panut.hospital_reservation_engine.asserts.AboveZero;
import com.panut.hospital_reservation_engine.infrastructure.hibernate.property.HibernateProperty;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;


public class HibernatePropertyTest implements IntegrationDevTest {
    @Autowired
    private HibernateProperty hibernateProperty;



    @Test
    void validProperty() {
        Assertions.assertTrue(AboveZero.of(hibernateProperty.getBatchSize()));
    }
}
