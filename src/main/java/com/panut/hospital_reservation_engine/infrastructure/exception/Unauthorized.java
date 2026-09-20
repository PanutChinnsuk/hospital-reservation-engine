package com.panut.hospital_reservation_engine.infrastructure.exception;

import lombok.Getter;

@Getter
public class Unauthorized extends RuntimeException {
    private boolean invalidToken;

    public Unauthorized(String message) {
        super(message);
    }

    public Unauthorized(String message,
                        boolean invalidToken) {
        super(message);
        this.invalidToken = invalidToken;
    }


}
