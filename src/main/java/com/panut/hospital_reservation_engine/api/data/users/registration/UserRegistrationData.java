package com.panut.hospital_reservation_engine.api.data.users.registration;

import com.panut.hospital_reservation_engine.infrastructure.annotation.regex.English;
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


    @English
    @Length(min = 8, max = 55)
    private String password;

    @English
    @Length(min = 8, max = 55)
    private String recoveryPassword;

    @NotBlank
    @Email
    @Length(min = 8, max = 250)
    private String email;


}
