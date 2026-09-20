package com.panut.hospital_reservation_engine.infrastructure.security.jwt;

import com.panut.hospital_reservation_engine.infrastructure.security.jwt.property.SecretKeyProperty;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;

@Component
public class SecretKeyProvider {
    private final SecretKeyProperty secretKeyProperty;

    public SecretKeyProvider(SecretKeyProperty secretKeyProperty) {
        this.secretKeyProperty = secretKeyProperty;
    }


    public SecretKey getKey() {

        return Keys.hmacShaKeyFor(
                secretKeyProperty.getApiKey().getBytes(StandardCharsets.UTF_8));
    }
}
