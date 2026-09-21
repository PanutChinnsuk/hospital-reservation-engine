package com.panut.hospital_reservation_engine.api.data.authentication;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class TwoFactorData {
    @NotBlank
    private String code;
}
