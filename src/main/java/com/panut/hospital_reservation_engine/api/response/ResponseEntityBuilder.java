package com.panut.hospital_reservation_engine.api.response;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ResponseEntityBuilder {

    public static <T>ResponseEntity<T> ok(T any) {
        return new ResponseEntity<T>(any, HttpStatus.OK);
    }
}
