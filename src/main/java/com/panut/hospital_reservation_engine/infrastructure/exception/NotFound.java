package com.panut.hospital_reservation_engine.infrastructure.exception;

public class NotFound extends RuntimeException {
    public NotFound(String message) {
        super(message);
    }
}
