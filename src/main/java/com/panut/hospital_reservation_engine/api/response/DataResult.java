package com.panut.hospital_reservation_engine.api.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DataResult<T> {
    private T body;
    private String message;


    public static DataResult<String> defaultValue(String any) {
        return new DataResult<>(null, any);
    }
}
