package com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.health;

import com.panut.hospital_reservation_engine.application.backend.users.sessions.pendingdeletecached.usersession.service.PendingDeleteCachedUserSessionService;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.health.status.PendingCachesClearStatus;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.property.RedisCacheKeys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class RedisHealth {
    private final RedisCacheKeys redisCacheKeys;
    private final RedisTemplate<String, String> healthTemplate;
    private final PendingDeleteCachedUserSessionService clearService;

    public RedisHealth(RedisCacheKeys redisCacheKeys,
                       @Qualifier("simpleStringRedisTemplate")
                       RedisTemplate<String, String> healthTemplate,
                       PendingDeleteCachedUserSessionService clearService) {
        this.redisCacheKeys = redisCacheKeys;
        this.healthTemplate = healthTemplate;
        this.clearService = clearService;
    }

    private boolean tryClearPendings() {
        PendingCachesClearStatus pendingCachesClearStatus = clearService.clearResult();

        while (pendingCachesClearStatus == PendingCachesClearStatus.ON_GOING) {
            pendingCachesClearStatus = clearService.clearResult();
        }

        if (pendingCachesClearStatus == PendingCachesClearStatus.FAILED) return false;


        return true;
    }

    @Scheduled(fixedDelay = 1000L * 60L * 2L)
    protected void check() {
        try {
            healthTemplate.opsForValue()
                    .set(redisCacheKeys.getHealthCheckKey(), "HELLOOOOO");

            log.info("Trying to clear pending delete caches.");
            boolean success = tryClearPendings();

            if (success) {
                log.info("Successfully clear all pending caches.");
                RedisHealthStatus.setRedisUp();
            }else {
                log.info("Failed to clear pending delete caches. Forcing redis status to down" +
                        " to prevent staled cached data.");
                RedisHealthStatus.setRedisDown();
            }

            log.info("Redis health check, status is up.");
        } catch (Exception e) {
            log.error(e.getLocalizedMessage());
            log.error("Redis health check, status is down.");
            RedisHealthStatus.setRedisDown();
        }
    }
}
