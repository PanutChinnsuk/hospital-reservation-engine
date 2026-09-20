package com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service;

import com.panut.hospital_reservation_engine.application.property.UserSessionProperty;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.UserSession;
import com.panut.hospital_reservation_engine.infrastructure.model.sharedmodel.VersionedAuthenticationSession;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.ReturnNullWhenRedisIsDown;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.RedisExecutor;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.CacheKeys;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUserSession;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.property.RedisCacheKeyPrefixes;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.*;
import java.util.stream.Collectors;

@Slf4j
@Service
public class RedisUserSessionCachingService {

    private final RedisTemplate<String, CachedUserSession> userSessionRedisTemplate;
    private final UserSessionProperty userSessionProperty;
    private final RedisCacheKeyPrefixes redisCacheKeyPrefixes;

    public RedisUserSessionCachingService(@Qualifier("userSessionRedisTemplate")
                                            RedisTemplate<String, CachedUserSession> userSessionRedisTemplate,
                                          UserSessionProperty userSessionProperty,
                                          RedisCacheKeyPrefixes redisCacheKeyPrefixes) {
        this.userSessionRedisTemplate = userSessionRedisTemplate;
        this.userSessionProperty = userSessionProperty;
        this.redisCacheKeyPrefixes = redisCacheKeyPrefixes;
    }

    @OverloadHelper
    public String toKey(final UUID sessionId) {

        return CacheKeys.getKey(sessionId, redisCacheKeyPrefixes.getUserSessionPrefix());
    }

    @OverloadHelper
    public Set<String> toKey(final Collection<UUID> sessionIds) {

        return sessionIds.stream().map(
                id -> toKey(id)
        ).collect(Collectors.toSet());
    }

    public void delete(final UUID sessionId) throws Exception {
        String key = toKey(sessionId);

        userSessionRedisTemplate.delete(key);
    }

    public void delete(Collection<UUID> sessionIds) throws Exception {
        Set<String> keys = toKey(sessionIds);

        userSessionRedisTemplate.delete(keys);
    }

    public void safeDelete(Collection<UUID> sessionIds) {
        Set<String> keys = toKey(sessionIds);

        RedisExecutor.execute(() -> userSessionRedisTemplate.delete(keys));
    }



    @ReturnNullWhenRedisIsDown
    public CachedUserSession safeGet(final UUID sessionId) {
        String key = toKey(sessionId);

        return RedisExecutor.executeWithFallback(() ->
                userSessionRedisTemplate.opsForValue()
                        .get(key));


    }

    @ReturnNullWhenRedisIsDown
    public CachedUserSession get(final UUID sessionId) throws Exception {
        String key = toKey(sessionId);

       return userSessionRedisTemplate.opsForValue()
               .get(key);
    }


    @ReturnNullWhenRedisIsDown
    public CachedUserSession safeGet(final UUID sessionId,
                                 final long version) {
        CachedUserSession cachedUserSession = safeGet(sessionId);

        if (cachedUserSession != null && !cachedUserSession.getVersion().equals(version)) {

            return null;
        }

        return cachedUserSession;


    }

    @ReturnNullWhenRedisIsDown
    public CachedUserSession safePut(final VersionedAuthenticationSession userSession) {
        CachedUserSession asCachedSession = userSession instanceof UserSession us
                ? us.toCachedExactUserSession()
                : (CachedUserSession) userSession;


        String key = toKey(userSession.getSessionId());

        log.info("CACHED USER SESSION OF ID: " + asCachedSession.getSessionId());
        log.info("CACHED USER ID: " + asCachedSession.getUser().getUserId());

        RedisExecutor.execute(() -> userSessionRedisTemplate.opsForValue()
                .set(key,
                        asCachedSession,
                        Duration.ofMinutes(userSessionProperty.getLifeTimeMinutes())));



        return safeGet(userSession.getSessionId());
    }


}
