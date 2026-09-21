package com.panut.hospital_reservation_engine.infrastructure.exception;

import lombok.Getter;

@Getter
public class Unauthorized extends RuntimeException {
    private boolean invalidToken;
    private String jwtIndividualKey;

    public Unauthorized(String message) {
        super(message);
    }

    public Unauthorized(String message,
                        boolean invalidToken,
                        String jwtIndividualKey) {
        super(message);
        this.invalidToken = invalidToken;
        this.jwtIndividualKey = jwtIndividualKey;
    }


}
