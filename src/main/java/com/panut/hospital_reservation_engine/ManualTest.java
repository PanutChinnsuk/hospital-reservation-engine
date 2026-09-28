package com.panut.hospital_reservation_engine;

import com.panut.hospital_reservation_engine.application.backend.authentication.impl.AuthenticationServiceImpl;
import com.panut.hospital_reservation_engine.application.backend.mail.MailSenderService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.pendingdeletecached.usersession.service.PendingDeleteCachedUserSessionService;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.UseCurrentUserIdIfProvidedUserIdIsNull;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.UserEmail;
import com.panut.hospital_reservation_engine.infrastructure.repository.*;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.property.SecretKeyProperty;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.JacksonJsonRedisSerializer;
import org.springframework.data.redis.serializer.RedisSerializer;
import org.springframework.data.redis.serializer.StringRedisSerializer;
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
import java.util.UUID;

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
    private final UserEmailRepository userEmailRepository;
    private final ProxyTestClass proxyTestClass;
    private final HospitalRepository hospitalRepository;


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
                      JwtTokenBuilder jwtTokenBuilder,
                      UserEmailRepository userEmailRepository,
                      ProxyTestClass proxyTestClass,
                      HospitalRepository hospitalRepository) {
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
        this.userEmailRepository = userEmailRepository;
        this.proxyTestClass = proxyTestClass;
        this.hospitalRepository = hospitalRepository;

    }




    @Transactional
    @Override
    public void run(String... args) throws Exception {







    }
}
