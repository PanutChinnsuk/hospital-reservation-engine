package com.panut.hospital_reservation_engine.application.backend.authentication.service.why;

import com.panut.hospital_reservation_engine.api.controller.AllowedAllAuthorizedUsers;
import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorData;
import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorRequest;
import com.panut.hospital_reservation_engine.api.data.authentication.TwoFactorVerificationData;
import com.panut.hospital_reservation_engine.api.data.users.credentials.PasswordChangeData;
import com.panut.hospital_reservation_engine.api.response.DataResult;
import com.panut.hospital_reservation_engine.application.backend.users.user.impl.UserCredentialServiceImpl;
import com.panut.hospital_reservation_engine.application.http.ServletRequestClientAddress;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenHeader;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.claims.JwtClaims;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/two-factor")
public class TFT_Controller {
    private final TFT_Auth tftAuth;


    public TFT_Controller(TFT_Auth tftAuth) {
        this.tftAuth = tftAuth;

    }


    @PostMapping("/request")
    public ResponseEntity<DataResult> request(@Valid @RequestBody TwoFactorRequest request,
                                              HttpServletRequest sr) {
        String token = JwtTokenHeader.getValidUserAccessIdentifier(sr);


        return new ResponseEntity<>(
                tftAuth.request(request, ServletRequestClientAddress.getRaw(sr), token),
                HttpStatus.OK);
    }

    @PostMapping("/get-granted")
    public ResponseEntity<DataResult> getGranted(@Valid @RequestBody TwoFactorData data,
                                              HttpServletRequest sr) {

        return new ResponseEntity<>(
                tftAuth.getGrant(TwoFactorVerificationData
                        .toData(data, sr),
                        JwtTokenHeader.getValidUserAccessIdentifier(sr)),
                HttpStatus.OK);
    }

    @PostMapping("/get-recovery-granted")
    public ResponseEntity<DataResult> getRecoveryGranted(@Valid @RequestBody TwoFactorData data,
                                                 HttpServletRequest sr) {

        return new ResponseEntity<>(
                tftAuth.getRecoveryGrant(TwoFactorVerificationData
                                .toData(data, sr),
                        JwtTokenHeader.getValidUserAccessIdentifier(sr)),
                HttpStatus.OK);
    }

    @PostMapping("/change-password")
    public ResponseEntity<DataResult> changePassword(@Valid @RequestBody PasswordChangeData data,
                                                     HttpServletRequest request) {

        tftAuth.changePassword(data,
                JwtTokenHeader.getValidTwoFactorSessionIdentifier(request));

        return new ResponseEntity<>(DataResult.defaultValue("Changed password."),
                HttpStatus.OK);
    }

    @PostMapping("/change-recovery-password")
    public ResponseEntity<DataResult> changeRecoveryPassword(@Valid @RequestBody PasswordChangeData data,
                                                     HttpServletRequest request) {

        tftAuth.changeRevPassword(data,
                JwtTokenHeader.getValidTwoFactorSessionIdentifier(request));

        return new ResponseEntity<>(DataResult.defaultValue("Changed rev password."),
                HttpStatus.OK);
    }

    @PostMapping("/verify-email")
    public ResponseEntity<DataResult> verifyEmail(@Valid @RequestBody TwoFactorData data,
                                                 HttpServletRequest sr) {

        return new ResponseEntity<>(
                tftAuth.verifyEmail(TwoFactorVerificationData
                        .toData(data, sr),
                        JwtTokenHeader.getValidUserAccessIdentifier(sr)),
                HttpStatus.OK);
    }


    @PostMapping("/otp-rev-code-create")
    public ResponseEntity<DataResult> createOtpRevCode() {

        return new ResponseEntity<>(
                tftAuth.otpRevCode(),
                HttpStatus.OK);
    }
}
