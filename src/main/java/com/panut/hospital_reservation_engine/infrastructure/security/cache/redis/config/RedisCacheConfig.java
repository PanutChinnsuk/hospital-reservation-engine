package com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.config;


import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUser;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.modelcache.CachedUserSession;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.connection.RedisConnectionFactory;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.data.redis.serializer.*;

@Configuration
public class RedisCacheConfig {



    private <T>RedisTemplate<String, T> getDefault(RedisConnectionFactory factory,
                                                   Class<T> tClass) {
        RedisTemplate<String, T> template = new RedisTemplate<>();

        template.setConnectionFactory(factory);

        RedisSerializer serializer = tClass.equals(String.class)
                ? serializer = new StringRedisSerializer()
                : new JacksonJsonRedisSerializer(tClass);



        template.setKeySerializer(new StringRedisSerializer());
        template.setValueSerializer(serializer);

        template.afterPropertiesSet();

        return template;
    }




    @Bean
    public RedisTemplate<String, CachedUser> userAuthorityRedisTemplate(RedisConnectionFactory factory) {
        return getDefault(factory, CachedUser.class);

    }

    @Bean
    public RedisTemplate<String, CachedUserSession> userSessionRedisTemplate(RedisConnectionFactory factory) {
        return getDefault(factory, CachedUserSession.class);

    }


    @Bean
    public RedisTemplate<String, String> jwtBlacklistRedisTemplate(RedisConnectionFactory factory) {
        return getDefault(factory, String.class);

    }

    @Bean
    public RedisTemplate<String, String> simpleStringRedisTemplate(RedisConnectionFactory factory) {
        return getDefault(factory, String.class);

    }


}
