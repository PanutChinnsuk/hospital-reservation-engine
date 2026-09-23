package com.panut.hospital_reservation_engine.infrastructure.security.jwt.filter;

import com.panut.hospital_reservation_engine.application.backend.users.sessions.usersession.query.UserSessionFinder;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.validator.AuthenticationSessionValidator;
import com.panut.hospital_reservation_engine.application.backend.users.user.query.UserFinder;
import com.panut.hospital_reservation_engine.application.http.ServletRequestClientAddress;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.VersionedAuthenticationSession;
import com.panut.hospital_reservation_engine.infrastructure.model.user.UserModel;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.claims.JwtClaims;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUser;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUserSession;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service.RedisUserAuthorityCachingService;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service.RedisUserSessionCachingService;
import io.jsonwebtoken.Claims;
import jakarta.servlet.http.HttpServletRequest;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

@Slf4j
@Component
public class UserSessionFilterCacheHandler {

    private final UserFinder userFinder;
    private final UserSessionFinder userSessionFinder;
    private final AuthenticationSessionValidator authenticationSessionValidator;

    private final RedisUserSessionCachingService redisUserSessionCachingService;
    private final RedisUserAuthorityCachingService redisUserAuthorityCachingService;


    public UserSessionFilterCacheHandler(UserFinder userFinder,
                                         UserSessionFinder userSessionFinder,
                                         AuthenticationSessionValidator authenticationSessionValidator,
                                         RedisUserSessionCachingService redisUserSessionCachingService,
                                         RedisUserAuthorityCachingService redisUserAuthorityCachingService) {

        this.userFinder = userFinder;
        this.userSessionFinder = userSessionFinder;
        this.authenticationSessionValidator = authenticationSessionValidator;
        this.redisUserSessionCachingService = redisUserSessionCachingService;
        this.redisUserAuthorityCachingService = redisUserAuthorityCachingService;
    }

    @Transactional
    public UserModel handle(Claims validated,
                             HttpServletRequest request,
                            String individualKey) {

        UUID sessionId = JwtClaims.getTokenId(validated);
        UUID userId = JwtClaims.getUUID(validated, JwtTokenBuilder.USER_ID_CLAIM);
        long version = JwtClaims.getVersion(validated);
        String clientAddress = ServletRequestClientAddress.getRaw(request);


        CachedUser cachedUser = redisUserAuthorityCachingService.safeGet(
                userId);


        CachedUserSession cachedUserSession = redisUserSessionCachingService
                .safeGet(sessionId, version);

        log.info("cachedUser from redis user authority caching service is null? " +
                Boolean.toString(cachedUser == null));
        log.info("cachedUserSession from redis user session caching service is null? " +
                Boolean.toString(cachedUserSession == null));


        UserModel userModel = cachedUser == null
                ? userFinder.getForAuthority(userId)
                : cachedUser;


        VersionedAuthenticationSession versionedAuthenticationSession = cachedUserSession == null
                ? userSessionFinder.getForValidation(sessionId)
                : cachedUserSession;



        authenticationSessionValidator
                .validateAuthenticationSession(versionedAuthenticationSession,
                        userModel, version, clientAddress, individualKey);


        if (userModel instanceof User u)
            redisUserAuthorityCachingService.safePut(u);


        if (versionedAuthenticationSession instanceof UserSession u)
            redisUserSessionCachingService.safePut(u);

        return userModel;
    }
}
