package com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.service;

import com.panut.hospital_reservation_engine.application.property.UserSessionProperty;
import com.panut.hospital_reservation_engine.infrastructure.annotation.clarity.OverloadHelper;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.ReturnNullWhenRedisIsDown;
import com.panut.hospital_reservation_engine.infrastructure.model.User;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.CacheKeys;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.property.RedisCacheKeyPrefixes;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.RedisExecutor;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUser;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.util.UUID;

@Service
public class RedisJwtBlacklistCachingService {

    private final RedisTemplate<String, String> jwtBlacklistRedisTemplate;
    private final UserSessionProperty userSessionProperty;


    public RedisJwtBlacklistCachingService(@Qualifier("jwtBlacklistRedisTemplate")
                                            RedisTemplate<String, String> jwtBlacklistRedisTemplate,
                                           UserSessionProperty userSessionProperty) {
        this.jwtBlacklistRedisTemplate = jwtBlacklistRedisTemplate;
        this.userSessionProperty = userSessionProperty;

    }



    @ReturnNullWhenRedisIsDown
    public String get(final String key) throws Exception {


        return jwtBlacklistRedisTemplate.opsForValue()
                .get(key);
    }


    public void put(final String key) throws Exception {
        jwtBlacklistRedisTemplate.opsForValue()
                .set(key, "blacklist",
                        Duration.ofMinutes(userSessionProperty.getLifeTimeMinutes()));


    }
}
