package com.panut.hospital_reservation_engine.infrastructure.security.jwt.claims;

import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.SecretKeyProvider;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class JwtClaims {
    private final SecretKeyProvider secretKeyProvider;

    public JwtClaims(SecretKeyProvider secretKeyProvider) {
        this.secretKeyProvider = secretKeyProvider;
    }


    public Claims getValidatedToken(final String token) {
        try {
            return Jwts.parser()
                    .verifyWith(secretKeyProvider.getKey())
                    .build()
                    .parseSignedClaims(token)
                    .getPayload();

        }catch (JwtException jwtException) {
            throw jwtException;
        }
    }

    public static final UUID getTokenId(final Claims validatedClaims) {
        return UUID.fromString(validatedClaims.getId());

    }

    public static final <T extends Enum<T>>T getEnum(final Claims validatedClaims,
                                        final Class<T> expectedEnumClass,
                                        final String claim) {
        String string = validatedClaims.get(claim).toString();

        return Enum.valueOf(expectedEnumClass, string);

    }

    public static final UUID getUUID(final Claims validatedClaims,
                                     final String claim) {
        return UUID.fromString(validatedClaims.get(claim).toString());

    }

    public static long getVersion(final Claims validatedClaims) {
        return Long.parseLong(validatedClaims
                .get(JwtTokenBuilder.VERSION_CLAIM).toString());
    }

    public static String getIndividualKey(final Claims validatedClaims) {
        return validatedClaims.get(
                JwtTokenBuilder.JWT_INDIVIDUAL_KEY_CLAIM).toString();

    }

    public static UUID getIndividualKeyAsUUID(final Claims validatedClaims) {
        return UUID.fromString(validatedClaims.get(
                JwtTokenBuilder.JWT_INDIVIDUAL_KEY_CLAIM).toString());

    }

}
