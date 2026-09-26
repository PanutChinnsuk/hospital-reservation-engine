package com.panut.hospital_reservation_engine;

import com.panut.hospital_reservation_engine.infrastructure.exception.Forbidden;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.model.Users;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.UUID;
import java.util.concurrent.atomic.AtomicReference;

@Component
public class TestConfig {
    @Autowired
    private FixtureSetup fixtureSetup;

    public static final String FAKE_USERNAME = "fakeUsername";
    public static final String FAKE_USER_EMAIL = "fakeEmail2521036@gmail.com";
    public static final String FAKE_USER_PASSWORD = "password";
    public static final String FAKE_USER_RECOVERY_PASSWORD = "password";




    public static AtomicReference<UUID> TEST_USER_ID = new AtomicReference<>();
    public static AtomicReference<User> TEST_USER = new AtomicReference<>();
    public static final String TEST_USERNAME = "user1";
    public static final String TEST_USER_PASSWORD = "admin";
    public static final String TEST_USER_RECOVERY_PASSWORD = "admin";
    public static final String TEST_USER_NEW_PASSWORD = "admin2";
    public static final String TEST_USER_EMAIL = "email25252@gmail.com";
    public static final String TEST_USER_CLIENT_ADDRESS = "clientAddress";
    public static final String TWO_FACTOR_TOKEN_MAP_KEY = "twoFactorToken";


    public static void setTestConfig(User user) {
        TEST_USER_ID.set(user.getUserId());
        TEST_USER.set(user);



    }


    public User getTestUser() {
        User user = TEST_USER.get();

        if (user == null) fixtureSetup.set();

        return TEST_USER.get();
    }

    public UUID getTestUserId() {
        UUID userId = TEST_USER_ID.get();

        if (userId == null) fixtureSetup.set();

        return TEST_USER_ID.get();
    }

}
