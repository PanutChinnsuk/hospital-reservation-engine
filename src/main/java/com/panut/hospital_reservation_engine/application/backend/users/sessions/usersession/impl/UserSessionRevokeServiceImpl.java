package com.panut.hospital_reservation_engine.application.backend.users.sessions.usersession.impl;

import com.panut.hospital_reservation_engine.application.backend.users.sessions.pendingdeletecached.usersession.service.PendingDeleteCachedUserSessionCreateService;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.usersession.query.UserSessionFinder;
import com.panut.hospital_reservation_engine.infrastructure.functionalinterface.ThrowingRunnable;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import com.panut.hospital_reservation_engine.infrastructure.repository.UserSessionRepository;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service.RedisUserSessionCachingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@Slf4j
public class UserSessionRevokeServiceImpl {
    private final UserSessionRepository userSessionRepository;
    private final UserSessionFinder userSessionFinder;
    private final RedisUserSessionCachingService redisUserSessionCachingService;
    private final PendingDeleteCachedUserSessionCreateService pendingDeleteCachedUserSessionCreateService;

    public UserSessionRevokeServiceImpl(UserSessionRepository userSessionRepository,
                                        UserSessionFinder userSessionFinder,
                                        RedisUserSessionCachingService redisUserSessionCachingService,
                                        PendingDeleteCachedUserSessionCreateService pendingDeleteCachedUserSessionCreateService) {
        this.userSessionRepository = userSessionRepository;
        this.userSessionFinder = userSessionFinder;
        this.redisUserSessionCachingService = redisUserSessionCachingService;
        this.pendingDeleteCachedUserSessionCreateService = pendingDeleteCachedUserSessionCreateService;
    }





    public void why(ThrowingRunnable onTry,
                    Runnable onFailed) {

        try {
            onTry.run();
        }catch (Exception e) {
            log.info(e.getLocalizedMessage());
            onFailed.run();
        }
    }

    public void revokeSession(final UUID sessionId) {
        UserSession userSession = userSessionFinder
                .findById(sessionId);

        userSession.revoke();

        why(() -> redisUserSessionCachingService.delete(userSession.getSessionId()),
                () -> pendingDeleteCachedUserSessionCreateService
                        .safeAddPending(userSession));

    }

    public void revokeAllSessions(final UUID userId) {
        List<UserSession> userSessions = userSessionFinder
                .findAllNonExpiredByUserIdForRevoke(userId);
        Set<UUID> sessionIds = userSessions
                .stream().map(UserSession::getSessionId).collect(Collectors.toSet());

        userSessionRepository.revokeAllSessions(sessionIds);

        why(() -> redisUserSessionCachingService.delete(sessionIds),
                () -> pendingDeleteCachedUserSessionCreateService
                        .safeAddPending(userSessions));


    }
}
