package com.panut.hospital_reservation_engine;

import com.panut.hospital_reservation_engine.model.Users;

import java.util.UUID;

public final class TestConfig {
    public static final String TEST_USERNAME = "user1";
    public static final String TEST_USER_NEW_PASSWORD = "password2";
    public static final String TEST_USER_EMAIL = "email25252@gmail.com";
    public static final String TWO_FACTOR_TOKEN_MAP_KEY = "twoFactorToken";

    //PERSISTED USER ENTITY ID
    public static final UUID TEST_USER_ID = UUID.fromString(
            "3f65dbd7-8852-47cc-82d8-397f74bbb7b5"
    );

    //PERSISTED USER ENTITY'S PASSWORD
    public static final String TEST_USER_PASSWORD = "admin";
    public static final String TEST_USER_RECOVERY_PASSWORD = "admin";

}
