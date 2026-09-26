package com.panut.hospital_reservation_engine.core.model.infolist.twofactor;

import java.util.EnumSet;

public enum TwoFactorTypeEnum {
    LOGIN_2FA,
    EMAIL_VERIFICATION,
    RECOVERY_PASSWORD_CHANGE,
    PASSWORD_CHANGE;


    public String asSubjectHeader() {

        return switch (this) {
            case LOGIN_2FA -> "LOGIN TWO-STEP VERIFICATION";
            case EMAIL_VERIFICATION -> "EMAIL VERIFICATION";
            case PASSWORD_CHANGE -> "PASSWORD CHANGE";
            case RECOVERY_PASSWORD_CHANGE -> "RECOVERY PASSWORD CHANGE";
        };
    }


}
