package com.panut.hospital_reservation_engine.infrastructure.exception;

public class AuthenticationAttemptsExceeded extends RuntimeException {
    public AuthenticationAttemptsExceeded(String message) {
        super(message);
    }
}
