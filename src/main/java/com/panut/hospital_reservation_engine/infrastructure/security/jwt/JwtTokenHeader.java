package com.panut.hospital_reservation_engine.infrastructure.security.jwt;

import com.panut.hospital_reservation_engine.infrastructure.exception.Forbidden;
import jakarta.annotation.Nullable;
import jakarta.servlet.http.HttpServletRequest;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class JwtTokenHeader {
    private static final String defaultTokenPrefixed = "Bearer ";
    private static final String defaultHeader = "Authorization";
    private static final String refreshTokenHeader = "SessionRefresh";
    private static final String twoFactorTokenHeader = "TwoFactorSession";

    private static String getDefaultToken(HttpServletRequest r,
                            @Nullable final String header) {


        String fromHeader = r.getHeader(
                header == null
                        ? defaultHeader
                        : header
        );

        if (fromHeader == null || fromHeader.isBlank() ||
                !fromHeader.startsWith(defaultTokenPrefixed)) {
            return null;
        }

        String subbed = fromHeader.substring(defaultTokenPrefixed.length());
        if (subbed == null || subbed.isBlank()) {
            return null;
        }


        return subbed;
    }

    private static String getValid(HttpServletRequest r,
                                   String header) {
        String token = getDefaultToken(r, header);
        if (token == null) throw new Forbidden("Required valid session identifer.");
        return token;
    }

    public static String safeGetUserAccessIdentifier(HttpServletRequest r) {
        return getDefaultToken(r, null);
    }

    public static String getValidUserAccessIdentifier(HttpServletRequest r) {
        return getValid(r, null);
    }



    public static String getValidUserAccessRefreshIdentifier(HttpServletRequest r) {
        return getValid(r, refreshTokenHeader);
    }

    public static String getValidTwoFactorSessionIdentifier(HttpServletRequest r) {
        return getValid(r, twoFactorTokenHeader);
    }

    public static String getTwoFactorSessionIdentifier(HttpServletRequest r) {
        return getDefaultToken(r, twoFactorTokenHeader);
    }

}
