package com.panut.hospital_reservation_engine.model;


import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenBuilder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class JwtTokens {
    @Autowired
    private JwtTokenBuilder jwtTokenBuilder;

    @Autowired
    private Sessions sessions;


    public String getUserAccessJwtTokenTest() {
        return jwtTokenBuilder.generateAuthToken(sessions.getUserSessionTest());
    }
}
