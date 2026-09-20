package com.panut.hospital_reservation_engine.application.backend.users.sessions.pendingdeletecached.usersession.service;

import com.panut.hospital_reservation_engine.application.backend.users.sessions.pendingdeletecached.usersession.query.PendingDeleteCachedUserSessionFinder;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.health.status.PendingCachesClearStatus;
import com.panut.hospital_reservation_engine.infrastructure.repository.PendingDeleteCachedUserSessionRepository;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service.RedisUserSessionCachingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;


@Service
@Slf4j
public class PendingDeleteCachedUserSessionService {
    private final PendingDeleteCachedUserSessionRepository pendingDeleteCachedUserSessionRepository;
    private final PendingDeleteCachedUserSessionFinder pendingDeleteCachedUserSessionFinder;
    private final RedisUserSessionCachingService redisUserSessionCachingService;

    public PendingDeleteCachedUserSessionService(PendingDeleteCachedUserSessionRepository pendingDeleteCachedUserSessionRepository,
                                                 PendingDeleteCachedUserSessionFinder pendingDeleteCachedUserSessionFinder,
                                                 RedisUserSessionCachingService redisUserSessionCachingService) {
        this.pendingDeleteCachedUserSessionRepository = pendingDeleteCachedUserSessionRepository;
        this.pendingDeleteCachedUserSessionFinder = pendingDeleteCachedUserSessionFinder;
        this.redisUserSessionCachingService = redisUserSessionCachingService;
    }


    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public PendingCachesClearStatus clearResult() {
        try {

            List<UUID> keys = pendingDeleteCachedUserSessionFinder.getPendings();

            log.info("Queried pending user sessions keys: " + keys.size());

            if (!keys.isEmpty()) {
                redisUserSessionCachingService.delete(keys);


                pendingDeleteCachedUserSessionRepository.completeKeys(keys);
                log.info("Successfully deleted pending keys.");
            }else {
                return PendingCachesClearStatus.COMPLETED;
            }


            log.info("Clear pendings succeeded (on going).");
            return PendingCachesClearStatus.ON_GOING;
        }catch (Exception e) {
            log.info(e.getLocalizedMessage());
            log.info("Failed to clear pending keys.");
            return PendingCachesClearStatus.FAILED;
        }
    }



}
