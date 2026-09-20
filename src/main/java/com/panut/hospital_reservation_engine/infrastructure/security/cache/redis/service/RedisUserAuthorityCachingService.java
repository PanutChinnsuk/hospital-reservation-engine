package com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service;

import com.panut.hospital_reservation_engine.application.property.UserSessionProperty;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.ReturnNullWhenRedisIsDown;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.RedisExecutor;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.CacheKeys;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUser;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.property.RedisCacheKeyPrefixes;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;

@Service
public class RedisUserAuthorityCachingService {

    private final RedisTemplate<String, CachedUser> userAuthorityRedisTemplate;
    private final UserSessionProperty userSessionProperty;
    private final RedisCacheKeyPrefixes redisCacheKeyPrefixes;

    public RedisUserAuthorityCachingService(@Qualifier("userAuthorityRedisTemplate")
                                            RedisTemplate<String, CachedUser> userAuthorityRedisTemplate,
                                            UserSessionProperty userSessionProperty,
                                            RedisCacheKeyPrefixes redisCacheKeyPrefixes) {
        this.userAuthorityRedisTemplate = userAuthorityRedisTemplate;
        this.userSessionProperty = userSessionProperty;
        this.redisCacheKeyPrefixes = redisCacheKeyPrefixes;
    }

    @OverloadHelper
    public String toKey(final UUID userId) {
        return CacheKeys.getKey(userId, redisCacheKeyPrefixes.getUserPrefix());
    }

    @ReturnNullWhenRedisIsDown
    public CachedUser safeGet(final UUID userId) {
        String key = toKey(userId);

        return RedisExecutor.executeWithFallback(() ->
                userAuthorityRedisTemplate.opsForValue()
                        .get(key));


    }

    @ReturnNullWhenRedisIsDown
    public CachedUser safePut(final User user) {
        CachedUser asCachedUser = user.toCachedUser();

        String key = toKey(user.getUserId());
        RedisExecutor.execute(() -> userAuthorityRedisTemplate.opsForValue()
                .set(key,
                        asCachedUser,
                        Duration.ofMinutes(userSessionProperty.getLifeTimeMinutes())));
        return safeGet(user.getUserId());
    }
}
