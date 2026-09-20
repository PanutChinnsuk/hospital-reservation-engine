package com.panut.hospital_reservation_engine.infrastructure.aop;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.reflect.MethodSignature;

import java.lang.annotation.Annotation;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
@Slf4j
public final class AspectMethodLog {



    public static void showCalledMethodTriggeredAOP(ProceedingJoinPoint proceedingJoinPoint,
                                                    Annotation any) {
        MethodSignature methodSignature = (MethodSignature) proceedingJoinPoint.getSignature();
        log.info(methodSignature.getMethod().getDeclaringClass() + " called in " +
                any.toString() + " of method " +
                methodSignature.getMethod().getName());

    }
}
