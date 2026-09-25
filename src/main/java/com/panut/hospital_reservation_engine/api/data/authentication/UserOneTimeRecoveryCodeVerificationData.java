package com.panut.hospital_reservation_engine.api.data.authentication;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.panut.hospital_reservation_engine.application.http.ServletRequestClientAddress;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenHeader;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UserOneTimeRecoveryCodeVerificationData extends TwoFactorVerificationData {
    @NotBlank
    private String twoFactorToken;

    @NotBlank
    private String clientAddress;





    @JsonIgnore
    public static UserOneTimeRecoveryCodeVerificationData toData(HttpServletRequest request) {

        return new UserOneTimeRecoveryCodeVerificationData(
                JwtTokenHeader.getValidTwoFactorSessionIdentifier(request),
                ServletRequestClientAddress.getRaw(request)

        );
    }

    @Override
    @JsonIgnore
    public String getCode() {
        return null;
    }
}
