package com.panut.hospital_reservation_engine;

import com.panut.hospital_reservation_engine.application.backend.authentication.impl.AuthenticationServiceImpl;
import com.panut.hospital_reservation_engine.application.backend.mail.MailSenderService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.pendingdeletecached.usersession.service.PendingDeleteCachedUserSessionService;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRepository;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRoleRepository;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRoleTypeRepository;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.property.SecretKeyProperty;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.SecureRandom;
import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.ZoneOffset;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@Component
public class ManualTest implements CommandLineRunner {
    private final SecretKeyProperty secretKeyProperty;
    private final UserRepository userRepository;
    private final UserRoleRepository userRoleRepository;
    private final UserRoleTypeRepository userRoleTypeRepository;
    private final EncoderService encoderService;
    private final AuthenticationServiceImpl authenticationService;
    private final RedisTemplate<String, String> test;
    private final PendingDeleteCachedUserSessionService pendingDeleteCachedUserSessionService;
    private final MailSenderService mailSenderService;
    private final SecureRandom secureRandom;
    private final JwtTokenBuilder jwtTokenBuilder;


    public ManualTest(SecretKeyProperty secretKeyProperty,
                      UserRepository userRepository,
                      UserRoleTypeRepository userRoleTypeRepository,
                      UserRoleRepository userRoleRepository,
                      EncoderService encoderService,
                      AuthenticationServiceImpl authenticationService,
                      @Qualifier("simpleStringRedisTemplate")
                      RedisTemplate<String, String> test,
                      PendingDeleteCachedUserSessionService pendingDeleteCachedUserSessionService,
                      MailSenderService mailSenderService,
                      SecureRandom secureRandom,
                      JwtTokenBuilder jwtTokenBuilder) {
        this.secretKeyProperty = secretKeyProperty;
        this.userRepository = userRepository;
        this.userRoleRepository = userRoleRepository;
        this.userRoleTypeRepository = userRoleTypeRepository;
        this.encoderService = encoderService;
        this.authenticationService = authenticationService;
        this.test = test;
        this.pendingDeleteCachedUserSessionService = pendingDeleteCachedUserSessionService;
        this.mailSenderService = mailSenderService;
        this.secureRandom = secureRandom;
        this.jwtTokenBuilder = jwtTokenBuilder;
    }



    @Transactional
    @Override
    public void run(String... args) throws Exception {

        LocalDateTime now = LocalDateTime.now().plus(10, ChronoUnit.MINUTES);
        Instant instant = now.toInstant(
                ZoneOffset.of("+07:00")
        );


        String toKey = "ssecretssecretk36362652sssecretk36362652sssecretk36362652sk36362652s";
        SecretKey testKey = Keys.hmacShaKeyFor(toKey.getBytes(StandardCharsets.UTF_8));

        System.out.println("BEFORE JWT");
        System.out.println(now);
        System.out.println(instant);
        System.out.println("BEFORE JWT");
       // mailSenderService.testSend();
        //test.opsForValue().set("ass", "shit");
       // boolean success = pendingDeleteCachedUserSessionService.tryClearPendings();

       // System.out.println(success);

        String jwt = Jwts.builder()
                .issuedAt(new Date())
                .expiration(Date.from(instant))
                .signWith(testKey)
                .compact();

        Claims claims = Jwts.parser()
                .verifyWith(testKey)
                .build()
                .parseSignedClaims(jwt)
                .getPayload();

        System.out.println("AFTER JWT");
        System.out.println(claims.getExpiration());

        System.out.println("AFTER JWT");

    }
}
