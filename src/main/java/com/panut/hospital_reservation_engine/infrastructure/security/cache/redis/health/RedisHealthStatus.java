package com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.health;

import java.util.concurrent.atomic.AtomicBoolean;


public class RedisHealthStatus {
    private static AtomicBoolean redisDown = new AtomicBoolean(true);


    public static void setRedisDown() {
        redisDown.compareAndSet(false, true);
    }

    public static void setRedisUp() {
        redisDown.compareAndSet(true, false);
    }

    public static boolean getRedisStatus() {
        return redisDown.get();
    }

    public static boolean isDown() {
        return redisDown.get();
    }

    public static boolean isUp() {
        return !redisDown.get();
    }



}
