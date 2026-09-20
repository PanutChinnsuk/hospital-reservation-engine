package com.panut.hospital_reservation_engine.infrastructure.security.cache;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.UUID;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CacheKeys {

    public static final String getKey(UUID id, String prefixed) {
        return prefixed + ":" + id.toString();
    }

    public static final String getKey(String any, String prefixed) {
        if (any.startsWith(prefixed)) return any;

        return prefixed + ":" + any;
    }


}
