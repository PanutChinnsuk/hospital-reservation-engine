package com.panut.hospital_reservation_engine;

import com.panut.hospital_reservation_engine.application.backend.authentication.impl.AuthenticationServiceImpl;
import com.panut.hospital_reservation_engine.application.backend.mail.MailSenderService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.pendingdeletecached.usersession.service.PendingDeleteCachedUserSessionService;
import com.panut.hospital_reservation_engine.application.encoder.EncoderService;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRepository;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRoleRepository;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserRoleTypeRepository;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.property.SecretKeyProperty;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.boot.CommandLineRunner;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.security.SecureRandom;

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
                      SecureRandom secureRandom) {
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
    }



    @Transactional
    @Override
    public void run(String... args) throws Exception {


       // mailSenderService.testSend();
        //test.opsForValue().set("ass", "shit");
       // boolean success = pendingDeleteCachedUserSessionService.tryClearPendings();

       // System.out.println(success);

    }
}
