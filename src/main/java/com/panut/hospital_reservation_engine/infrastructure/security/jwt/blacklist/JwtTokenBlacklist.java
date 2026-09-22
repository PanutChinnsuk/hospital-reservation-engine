package com.panut.hospital_reservation_engine.infrastructure.security.jwt.blacklist;

import com.github.benmanes.caffeine.cache.Cache;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.exception.Unauthorized;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.CacheKeys;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.property.RedisCacheKeyPrefixes;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service.RedisJwtBlacklistCachingService;
import com.panut.hospital_reservation_engine.infrastructure.security.interceptor.UnauthorizedApiRateLimitInterceptor;
import com.panut.hospital_reservation_engine.infrastructure.security.jwt.JwtTokenBuilder;
import io.jsonwebtoken.Claims;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class JwtTokenBlacklist {
    private final RedisJwtBlacklistCachingService redisJwtBlacklistCachingService;
    private final Cache<String, String> jwtBlacklistCache;
    private final RedisCacheKeyPrefixes redisCacheKeyPrefixes;
    private final UnauthorizedApiRateLimitInterceptor unauthorizedApiRateLimitInterceptor;

    public JwtTokenBlacklist(RedisJwtBlacklistCachingService redisJwtBlacklistCachingService,
                             @Qualifier("jwtBlacklistCache")
                             Cache<String, String> jwtBlacklistCache,
                             RedisCacheKeyPrefixes redisCacheKeyPrefixes,
                             UnauthorizedApiRateLimitInterceptor unauthorizedApiRateLimitInterceptor) {
        this.redisJwtBlacklistCachingService = redisJwtBlacklistCachingService;
        this.jwtBlacklistCache = jwtBlacklistCache;
        this.redisCacheKeyPrefixes = redisCacheKeyPrefixes;
        this.unauthorizedApiRateLimitInterceptor = unauthorizedApiRateLimitInterceptor;
    }


    @OverloadHelper
    private String toKey(final String jwt) {
        return CacheKeys.getKey(jwt, redisCacheKeyPrefixes.getJwtBlacklistPrefix());
    }

    public void checkBlacklist(final String jwtIndividualKey) {
        unauthorizedApiRateLimitInterceptor
                .handle(jwtIndividualKey);

        String key = toKey(jwtIndividualKey);
        boolean fromRedis = false;
        boolean fromCaffeine = jwtBlacklistCache.getIfPresent(key) != null;

        try {
            fromRedis = redisJwtBlacklistCachingService.get(key) != null;
        }catch (Exception e) {
            log.info("Failed to check blacklist jwt via redis.");
        }

        boolean isBlacklisted = fromCaffeine || fromRedis;
        log.info("Check if jwt is blacklisted. is blacklisted: " + isBlacklisted);

        if (isBlacklisted) throw new Unauthorized("Blacklisted session.");
    }



    public void blacklist(final String jwtIndividualKey) {
        String key = toKey(jwtIndividualKey);
        log.info("Blacklisting jwt. Key " + key);

        try {
            redisJwtBlacklistCachingService.put(key);
            log.info("Successfully blacklisted jwt via redis.");
        }catch (Exception e) {
            log.error(e.getLocalizedMessage());
            log.info("Failed to blacklist jwt via redis.");
        }
        jwtBlacklistCache.put(key, "blacklist");
        log.info("Successfully blacklisted jwt via caffeine cache.");
    }
}
