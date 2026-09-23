package com.panut.hospital_reservation_engine.application.backend.authentication.service.sessiontokens;



import com.panut.hospital_reservation_engine.application.SpringTransactionSynchronization;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.pendingdeletecached.usersession.service.PendingDeleteCachedUserSessionCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.userrefreshtoken.service.UserRefreshTokenCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.usersession.service.UserSessionCreateService;

import com.panut.hospital_reservation_engine.application.backend.users.sessions.validator.AuthenticationSessionValidator;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.VersionedAuthenticationSession;
import com.panut.hospital_reservation_engine.infrastructure.model.version.EntityVersion;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserRefreshToken;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenBuilder;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUserSession;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service.RedisUserAuthorityCachingService;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service.RedisUserSessionCachingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.UUID;

@Service
@Slf4j
public class AuthenticationSessionService {
    private final UserRefreshTokenCreateService userRefreshTokenCreateService;
    private final UserSessionCreateService userSessionCreateService;
    private final JwtTokenBuilder jwtTokenBuilder;
    private final AuthenticationSessionValidator authenticationSessionValidator;
    private final RedisUserAuthorityCachingService redisUserAuthorityCachingService;
    private final RedisUserSessionCachingService redisUserSessionCachingService;
    private final PendingDeleteCachedUserSessionCreateService pendingDeleteCachedUserSessionCreateService;

    public AuthenticationSessionService(UserRefreshTokenCreateService userRefreshTokenCreateService,
                                        UserSessionCreateService userSessionCreateService,
                                        JwtTokenBuilder jwtTokenBuilder,
                                        AuthenticationSessionValidator authenticationSessionValidator,
                                        RedisUserAuthorityCachingService redisUserAuthorityCachingService,
                                        RedisUserSessionCachingService redisUserSessionCachingService,
                                        PendingDeleteCachedUserSessionCreateService pendingDeleteCachedUserSessionCreateService) {

        this.userRefreshTokenCreateService = userRefreshTokenCreateService;
        this.userSessionCreateService = userSessionCreateService;
        this.jwtTokenBuilder = jwtTokenBuilder;
        this.authenticationSessionValidator = authenticationSessionValidator;
        this.redisUserAuthorityCachingService = redisUserAuthorityCachingService;
        this.redisUserSessionCachingService = redisUserSessionCachingService;
        this.pendingDeleteCachedUserSessionCreateService = pendingDeleteCachedUserSessionCreateService;
    }



    private boolean cacheUserSession(final VersionedAuthenticationSession session) {
          return redisUserSessionCachingService
                  .safePut(session) != null;

    }

    private void cacheUserAuthority(final User user) {
        redisUserAuthorityCachingService
                .safePut(user);

    }


    private void failSafeStaledUserSession(UUID sessionId,
                     long afterCommitVersion) {
        CachedUserSession newCachedUserSession;

        try {
            newCachedUserSession = redisUserSessionCachingService.get(sessionId);
        }catch (Exception e) {
            pendingDeleteCachedUserSessionCreateService
                    .forcedAddPending(sessionId);
            return;
        }



        if (newCachedUserSession != null &&
                !newCachedUserSession.getVersion().equals(afterCommitVersion)) {
            log.info("Replaced cached user session version not matched.");
            try {
                log.info("Forced delete replaced cached user session.");

                redisUserSessionCachingService.delete(sessionId);
            }catch (Exception e) {
                log.info("Forced add pending in refresh session failsafe.");
                log.error(e.getLocalizedMessage());
                pendingDeleteCachedUserSessionCreateService
                        .forcedAddPending(sessionId);

            }


        }



    }


    private void replaceUserSessionCache(final UserSession userSession) {
        boolean success =
                cacheUserSession(userSession.toCachedFutureCommitUserSession());

        if (!success) {
            log.info("Failed to replace with new user session cache, called pending delete.");
            pendingDeleteCachedUserSessionCreateService
                    .safeAddPending(userSession);
            return;
        }


        long afterCommitVersion = EntityVersion.getNextVersion(userSession);
        SpringTransactionSynchronization
                .runAfterTransaction(() -> failSafeStaledUserSession(userSession.getSessionId(),
                        afterCommitVersion));

    }




    public Map<String,String> refresh(final UserRefreshToken oldUserRefreshToken) {

        UserSession userSession = oldUserRefreshToken.getSession();
        UserRefreshToken newUserRefreshToken = userRefreshTokenCreateService
                .createUserRefreshToken(userSession);




        String userSessionJWT = jwtTokenBuilder.generateAuthToken(userSession,
                EntityVersion.getNextVersion(userSession));
        String refreshSessionJWT = jwtTokenBuilder
                .generateRefreshToken(newUserRefreshToken);


        replaceUserSessionCache(userSession);


        return Map.of("sessionToken", userSessionJWT,
                "refreshToken", refreshSessionJWT);

    }


    public Map<String,String> getAuthenticationTokens(final User user,
                                                      final String clientAddress) {
        UserSession userSession = userSessionCreateService
                .createUserSession(user, clientAddress);

        UserRefreshToken userRefreshToken = userRefreshTokenCreateService
                .createUserRefreshToken(userSession);




        String userSessionJWT = jwtTokenBuilder.generateAuthToken(userSession);
        String refreshSessionJWT = jwtTokenBuilder
                .generateRefreshToken(userRefreshToken);


        cacheUserSession(userSession);
        cacheUserAuthority(user);



        return Map.of("sessionToken", userSessionJWT,
                "refreshToken", refreshSessionJWT);

    }
}
