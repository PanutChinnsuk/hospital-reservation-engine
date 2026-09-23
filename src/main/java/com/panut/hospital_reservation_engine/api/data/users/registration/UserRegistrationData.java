package com.panut.hospital_reservation_engine.api.data.users.registration;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import org.hibernate.validator.constraints.Length;

@Data
public class UserRegistrationData {
    @NotBlank
    @Length(min = 3, max = 40)
    private String username;

    @NotBlank
    @Pattern(regexp = "^[a-zA-Z0-9?$%#()+/_\\\\@&!<>{}*-]+$")
    @Length(min = 8, max = 55)
    private String password;

    @NotBlank
    @Email
    @Length(min = 8, max = 250)
    private String email;


}
