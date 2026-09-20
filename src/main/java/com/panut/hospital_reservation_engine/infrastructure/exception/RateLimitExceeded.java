package com.panut.hospital_reservation_engine.infrastructure.exception;

public class RateLimitExceeded extends RuntimeException {
    public RateLimitExceeded(String message) {
        super(message);
    }
}
