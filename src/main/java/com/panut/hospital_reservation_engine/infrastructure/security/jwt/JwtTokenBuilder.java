package com.panut.hospital_reservation_engine.infrastructure.security.jwt;

import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.TwoFactorSession;
import com.panut.hospital_reservation_engine.infrastructure.model.version.EntityVersion;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserRefreshToken;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import io.jsonwebtoken.JwtBuilder;
import io.jsonwebtoken.Jwts;
import jakarta.annotation.Nullable;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.ZoneOffset;
import java.util.Date;

@Slf4j
@Component
public class JwtTokenBuilder {
    private final SecretKeyProvider secretKeyProvider;

    public static final String USER_ID_CLAIM = "userId";
    public static final String VERSION_CLAIM = "version";
    public static final String TWO_FACTOR_TYPE_CLAIM = "twoFactorType";


    public JwtTokenBuilder(SecretKeyProvider secretKeyProvider) {
        this.secretKeyProvider = secretKeyProvider;
    }


    private String finalizedJwt(JwtBuilder builder) {

        return builder.signWith(secretKeyProvider.getKey())
                .compact();
    }

    private JwtBuilder getDefaultToken(LocalDateTime expiresAt) {


        return Jwts.builder()
                .issuedAt(new Date())
                .expiration(Date.from(
                        expiresAt.toInstant(
                                ZoneOffset.UTC
                        )
                ));
    }

    private String authToken(final UserSession userSession,
                             final @Nullable Long version) {
        Long compare = version == null
                ? EntityVersion.getVersion(userSession)
                : version;

        log.info(String.valueOf(EntityVersion.getVersion(userSession)));

        return finalizedJwt(
                getDefaultToken(userSession.getExpiresAt())
                        .id(userSession.getSessionId().toString())
                        .claim(USER_ID_CLAIM, userSession.getUser()
                                .getUserId().toString())
                        .claim(VERSION_CLAIM, compare.toString())
        );
    }


    public String generateAuthToken(final UserSession userSession) {
        return authToken(userSession, null);
    }

    public String generateAuthToken(final UserSession userSession,
                                    final Long futureVersion) {
        return authToken(userSession, futureVersion);
    }

    public String generateRefreshToken(final UserRefreshToken userRefreshToken) {


        return finalizedJwt(
                getDefaultToken(userRefreshToken.getExpiresAt())
                        .setId(userRefreshToken.getSessionId().toString())
        );
    }

    public String generateTwoFactorToken(final TwoFactorSession twoFactorSession) {


        return finalizedJwt(
                getDefaultToken(twoFactorSession.getExpiresAt())
                        .setId(twoFactorSession.getSessionId().toString())
                        .claim(TWO_FACTOR_TYPE_CLAIM, twoFactorSession.getTwoFactorCode()
                                .getTwoFactorTypeEnum().name())
        );
    }



}
