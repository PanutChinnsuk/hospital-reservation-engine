package com.panut.hospital_reservation_engine.infrastructure.aop.aspects;

import com.panut.hospital_reservation_engine.infrastructure.aop.AspectMethodLog;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.ReturnNullWhenRedisIsDown;
import com.panut.hospital_reservation_engine.infrastructure.security.cache.redis.health.RedisHealthStatus;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

@Component
@Aspect
@Slf4j
public class ReturnNullWhenRedisIsDownAspect {


    @Around("@annotation(returnNullWhenRedisIsDown)")
    public Object returnNull(ProceedingJoinPoint proceedingJoinPoint,
                             ReturnNullWhenRedisIsDown returnNullWhenRedisIsDown) throws Throwable {
        AspectMethodLog.showCalledMethodTriggeredAOP(proceedingJoinPoint, returnNullWhenRedisIsDown);

        if (RedisHealthStatus.isDown()) {
            log.info("Redis status is currently down, return cached value as null without " +
                    "hitting redis.");
            return null;
        }

        return proceedingJoinPoint.proceed();
    }
}
