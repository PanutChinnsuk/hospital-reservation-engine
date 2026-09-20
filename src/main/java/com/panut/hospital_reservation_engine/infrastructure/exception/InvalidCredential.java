package com.panut.hospital_reservation_engine.infrastructure.exception;

public class InvalidCredential extends RuntimeException {
    public InvalidCredential(String message) {
        super(message);
    }
}
