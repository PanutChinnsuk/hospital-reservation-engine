package com.panut.hospital_reservation_engine.api.controller;

import com.panut.hospital_reservation_engine.api.data.authentication.AuthenticationData;
import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorData;
import com.panut.hospital_reservation_engine.api.data.users.sessions.usersession.UserAllSessionsRevokeData;
import com.panut.hospital_reservation_engine.api.data.users.sessions.usersession.UserSessionRevokeData;
import com.panut.hospital_reservation_engine.api.response.DataResult;
import com.panut.hospital_reservation_engine.api.response.ResponseEntityBuilder;
import com.panut.hospital_reservation_engine.application.backend.authentication.service.AuthServ;
import com.panut.hospital_reservation_engine.application.http.ServletRequestClientAddress;
import com.panut.hospital_reservation_engine.infrastructure.security.interceptor.AuthRateLimitInterceptor;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenHeader;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthServ authServ;

    public AuthController(AuthServ authServ) {
        this.authServ = authServ;
    }

    @PostMapping("/login")
    public ResponseEntity<DataResult<Map<String,String>>> ass(
            @RequestBody @Valid AuthenticationData data,
            HttpServletRequest request) {
        request.setAttribute(AuthRateLimitInterceptor
                .LOGIN_USERNAME_KEY_ATTRIBUTE, data.getUsername());

        return ResponseEntityBuilder.ok(
                authServ.doSOMETHING(data, ServletRequestClientAddress.getRaw(request))
        );
    }

    @PostMapping("/login/verify-2fa")
    public ResponseEntity<DataResult<Map<String,String>>> verifyLogin(
            @RequestBody @Valid TwoFactorData data,
            HttpServletRequest request) {
        String token = JwtTokenHeader.getValidTwoFactorSessionIdentifier(request);

        return ResponseEntityBuilder.ok(
                authServ.verify2FA(data, ServletRequestClientAddress.getRaw(request),
                        token)
        );
    }

    @GetMapping("/refresh")
    public ResponseEntity<DataResult<Map<String,String>>> ass2(HttpServletRequest request) {

        String refreshJwt = JwtTokenHeader
                .getValidUserAccessRefreshIdentifier(request);
        String userAccessJwt = JwtTokenHeader.getValidUserAccessIdentifier(request);

        return ResponseEntityBuilder.ok(
                authServ.ass(refreshJwt, userAccessJwt,
                        ServletRequestClientAddress.getRaw(request))
        );
    }

    @GetMapping("/test")
    public ResponseEntity<DataResult<String>> test() {


        return ResponseEntityBuilder.ok(
                DataResult.defaultValue("good")
        );
    }


    @PostMapping("/ass/revokesession")
    public ResponseEntity<DataResult<String>> revokedSingle(
            @RequestBody @Valid UserSessionRevokeData data) {


        return ResponseEntityBuilder.ok(
                authServ.revokeOne(data)
        );
    }

    @PostMapping("/ass/clearsessions")
    public ResponseEntity<DataResult<String>> revokedAll(
            @RequestBody @Valid UserAllSessionsRevokeData data) {

        return ResponseEntityBuilder.ok(
                authServ.revokeBatch(data)
        );
    }
}
