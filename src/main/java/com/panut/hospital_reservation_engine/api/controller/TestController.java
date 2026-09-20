package com.panut.hospital_reservation_engine.api.controller;

import com.panut.hospital_reservation_engine.api.data.authentication.AuthenticationData;
import com.panut.hospital_reservation_engine.api.data.users.sessions.usersession.UserAllSessionsRevokeData;
import com.panut.hospital_reservation_engine.api.data.users.sessions.usersession.UserSessionRevokeData;
import com.panut.hospital_reservation_engine.api.response.DataResult;
import com.panut.hospital_reservation_engine.api.response.ResponseEntityBuilder;
import com.panut.hospital_reservation_engine.application.backend.authentication.service.AuthServ;
import com.panut.hospital_reservation_engine.application.http.ServletRequestClientAddress;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenHeader;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class TestController {
    private final AuthServ authServ;

    public TestController(AuthServ authServ) {
        this.authServ = authServ;
    }



    @GetMapping("/test")
    public ResponseEntity<DataResult<String>> test() {


        return ResponseEntityBuilder.ok(
                DataResult.defaultValue("good")
        );
    }



}
