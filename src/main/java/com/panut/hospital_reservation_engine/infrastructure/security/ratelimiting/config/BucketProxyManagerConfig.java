package com.panut.hospital_reservation_engine.infrastructure.security.ratelimiting.config;

import com.panut.hospital_reservation_engine.infrastructure.security.cache.property.RedisConnectionProperty;
import io.github.bucket4j.Bucket;
import io.github.bucket4j.distributed.ExpirationAfterWriteStrategy;
import io.github.bucket4j.distributed.proxy.ExecutionStrategy;
import io.github.bucket4j.distributed.proxy.ProxyManager;
import io.github.bucket4j.redis.lettuce.Bucket4jLettuce;
import io.github.bucket4j.redis.lettuce.cas.LettuceBasedProxyManager;
import io.lettuce.core.*;
import io.lettuce.core.api.StatefulRedisConnection;
import io.lettuce.core.codec.ByteArrayCodec;
import io.lettuce.core.codec.RedisCodec;
import io.lettuce.core.codec.StringCodec;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.data.redis.connection.lettuce.LettuceConnectionFactory;

import java.time.Duration;

@Configuration
public class BucketProxyManagerConfig {
    private final RedisConnectionProperty redisConnectionProperty;

    public BucketProxyManagerConfig(RedisConnectionProperty redisConnectionProperty) {
        this.redisConnectionProperty = redisConnectionProperty;
    }

    private ClientOptions defaultClientOption() {
        TimeoutOptions timeoutOptions = TimeoutOptions.builder()
                .fixedTimeout(Duration.ofSeconds(3))
                .build();

        SocketOptions socketOptions = SocketOptions.builder()
                .connectTimeout(Duration.ofSeconds(3))
                .build();



        return ClientOptions.builder()
                .timeoutOptions(timeoutOptions)
                .socketOptions(socketOptions)
                .build();
    }

    private RedisClient defaultConnection() {
        RedisURI redisURI = redisConnectionProperty.getDefaultConnectionURI();

        RedisClient redisClient = RedisClient.create(redisURI);
        redisClient.setOptions(defaultClientOption());

        return redisClient;
    }

    @Bean
    @Lazy
    public LettuceBasedProxyManager<String> distributedProxyManager() {



        StatefulRedisConnection<String, byte[]> statefulRedisConnection
                = defaultConnection().connect(
                        RedisCodec.of(
                                StringCodec.UTF8,
                                ByteArrayCodec.INSTANCE
                        ));

       LettuceBasedProxyManager proxy =
               Bucket4jLettuce.casBasedBuilder(statefulRedisConnection)
                       .expirationAfterWrite(
                               ExpirationAfterWriteStrategy.
                                       basedOnTimeForRefillingBucketUpToMax(
                                               Duration.ofMinutes(1)
                                       )
                       ).build();


        return proxy;
    }


}
