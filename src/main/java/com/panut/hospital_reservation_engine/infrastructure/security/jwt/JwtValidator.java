package com.panut.hospital_reservation_engine.infrastructure.security.jwt;

import org.springframework.stereotype.Component;

@Component
public class JwtValidator {
    private final SecretKeyProvider secretKeyProvider;

    public JwtValidator(SecretKeyProvider secretKeyProvider) {
        this.secretKeyProvider = secretKeyProvider;
    }


}
