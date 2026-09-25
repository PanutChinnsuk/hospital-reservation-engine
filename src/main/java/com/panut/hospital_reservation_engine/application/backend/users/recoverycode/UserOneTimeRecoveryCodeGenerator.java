package com.panut.hospital_reservation_engine.application.backend.users.recoverycode;

import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class UserOneTimeRecoveryCodeGenerator {



    public String randomCode() {
        String temp = UUID.randomUUID().toString();


        return temp.substring(temp.length()-5, temp.length());
    }
}
