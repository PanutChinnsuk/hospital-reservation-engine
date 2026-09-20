package com.panut.hospital_reservation_engine.infrastructure.aop.aspects;

import com.panut.hospital_reservation_engine.infrastructure.aop.anno.ReturnBooleanWhenRedisIsDown;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.health.RedisHealth;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.health.RedisHealthStatus;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Component
@Aspect
@Slf4j
public class ReturnBooleanWhenRedisIsDownAspect {


    @Around("@annotation(returnBooleanWhenRedisIsDown)")
    public Object returnBool(ProceedingJoinPoint proceedingJoinPoint,
                             ReturnBooleanWhenRedisIsDown returnBooleanWhenRedisIsDown) throws Throwable {


        if (RedisHealthStatus.isDown()) {
            log.info("Redis status is currently down, return success value as false without " +
                    "hitting redis.");
            return returnBooleanWhenRedisIsDown.value();

        }



        return proceedingJoinPoint.proceed();
    }
}
