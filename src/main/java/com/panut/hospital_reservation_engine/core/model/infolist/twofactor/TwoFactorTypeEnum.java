package com.panut.hospital_reservation_engine.core.model.infolist.twofactor;

public enum TwoFactorTypeEnum {
    LOGIN_2FA;


    public String asSubjectHeader() {

        return switch (this) {
            case LOGIN_2FA -> "LOGIN TWO-STEP VERIFICATION";
        };
    }
}
