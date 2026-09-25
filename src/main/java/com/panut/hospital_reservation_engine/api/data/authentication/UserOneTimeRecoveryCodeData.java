package com.panut.hospital_reservation_engine.api.data.authentication;

import com.panut.hospital_reservation_engine.infrastructure.annotation.regex.English;
import lombok.Data;

@Data
public class UserOneTimeRecoveryCodeData {

    @English
    private String recoveryCode;

    @English
    private String recoveryPassword;
}
