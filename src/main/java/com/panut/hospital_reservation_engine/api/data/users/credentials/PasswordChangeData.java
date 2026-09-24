package com.panut.hospital_reservation_engine.api.data.users.credentials;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.panut.hospital_reservation_engine.infrastructure.annotation.regex.English;
import lombok.Data;

@Data
public class PasswordChangeData {

    @English
    private String oldPassword;

    @English
    private String confirmedOldPassword;

    @English
    private String newPassword;


    @JsonIgnore
    public boolean confirmedOldPasswordMatched() {
        return oldPassword.equals(confirmedOldPassword);
    }

    @JsonIgnore
    public boolean oldPasswordMatchedNewPassword() {
        return oldPassword.equals(newPassword);
    }


}
