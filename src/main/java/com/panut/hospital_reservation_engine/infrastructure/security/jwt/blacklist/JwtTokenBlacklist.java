package com.panut.hospital_reservation_engine.infrastructure.security.jwt.blacklist;

import com.github.benmanes.caffeine.cache.Cache;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.exception.Unauthorized;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.CacheKeys;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.property.RedisCacheKeyPrefixes;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service.RedisJwtBlacklistCachingService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class JwtTokenBlacklist {
    private final RedisJwtBlacklistCachingService redisJwtBlacklistCachingService;
    private final Cache<String, String> jwtBlacklistCache;
    private final RedisCacheKeyPrefixes redisCacheKeyPrefixes;

    public JwtTokenBlacklist(RedisJwtBlacklistCachingService redisJwtBlacklistCachingService,
                             @Qualifier("jwtBlacklistCache")
                             Cache<String, String> jwtBlacklistCache,
                             RedisCacheKeyPrefixes redisCacheKeyPrefixes) {
        this.redisJwtBlacklistCachingService = redisJwtBlacklistCachingService;
        this.jwtBlacklistCache = jwtBlacklistCache;
        this.redisCacheKeyPrefixes = redisCacheKeyPrefixes;
    }


    @OverloadHelper
    private String toKey(final String jwt) {
        return CacheKeys.getKey(jwt, redisCacheKeyPrefixes.getJwtBlacklistPrefix());
    }

    public void checkBlacklist(final String jwt) {
        String key = toKey(jwt);
        boolean fromRedis = false;
        boolean fromCaffeine = false;

        try {
            fromRedis = redisJwtBlacklistCachingService.get(key) != null;
        }catch (Exception e) {
            fromCaffeine = jwtBlacklistCache.getIfPresent(key) != null;
        }

        log.info("Check if jwt is blacklisted.");

        if (fromRedis || fromCaffeine) throw new Unauthorized("Blacklisted session.");
    }

    public void blacklist(final String jwt) {
        String key = toKey(jwt);

        try {
            redisJwtBlacklistCachingService.put(key);
            log.info("Successfully blacklisted jwt via redis.");
        }catch (Exception e) {
            log.error(e.getLocalizedMessage());
            log.info("Failed to blacklist jwt via redis.");
        }
        jwtBlacklistCache.put(key, jwt);
        log.info("Successfully blacklisted jwt via caffeine cache.");
    }
}
