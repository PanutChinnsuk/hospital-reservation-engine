package com.panut.hospital_reservation_engine.infrastructure.exception;

public class Forbidden extends RuntimeException {
    public Forbidden(String message) {
        super(message);
    }
}
