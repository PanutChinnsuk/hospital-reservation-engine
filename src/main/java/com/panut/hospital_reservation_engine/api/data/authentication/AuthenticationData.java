package com.panut.hospital_reservation_engine.api.data.authentication;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AuthenticationData {
    @NotBlank
    private String username;

    @NotBlank
    private String password;
}
