package com.panut.hospital_reservation_engine;

import com.panut.hospital_reservation_engine.integration.IntegrationDevTest;
import lombok.extern.slf4j.Slf4j;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.test.context.event.annotation.BeforeTestClass;

@Component
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
@Slf4j
@Order(1)
public class FixtureTest implements IntegrationDevTest {
    @Autowired
    private TestConfig testConfig;






    @Test
    public void testUserIdNotNull() {

        Assertions.assertNotNull(testConfig.getTestUserId());
        Assertions.assertNotNull(testConfig.getTestUser());
    }

}
