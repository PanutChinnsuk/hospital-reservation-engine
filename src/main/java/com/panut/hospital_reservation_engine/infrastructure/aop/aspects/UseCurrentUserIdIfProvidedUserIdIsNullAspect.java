package com.panut.hospital_reservation_engine.infrastructure.aop.aspects;

import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.UseCurrentUserIdIfProvidedUserIdIsNull;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.param.AutofillUserIdIfNull;
import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.UUID;

@Component
@Aspect
@Slf4j
public class UseCurrentUserIdIfProvidedUserIdIsNullAspect {


    @Around("@annotation(anno)")
    public Object autoFill(ProceedingJoinPoint proceedingJoinPoint,
                           UseCurrentUserIdIfProvidedUserIdIsNull anno) throws Throwable {
        Object[] params = proceedingJoinPoint.getArgs();
        MethodSignature sig = (MethodSignature)
                proceedingJoinPoint.getSignature();
        Parameter[] parameters = sig.getMethod().getParameters();


        int firstParameterIndex = 0;

        String className = UseCurrentUserIdIfProvidedUserIdIsNull.class.getSimpleName();
        if (parameters.length <= 0) throw new IllegalStateException(className +
                " required atleast 1 parameter.");
        Parameter firstParameter = parameters[firstParameterIndex];

        if (!firstParameter.isAnnotationPresent(AutofillUserIdIfNull.class)) {
            throw new IllegalStateException(String.format(
                    className +
                            " first parameter must have %s annotation.",
                    AutofillUserIdIfNull.class.getSimpleName()
            ));
        }

        Object firstParamValue = params[firstParameterIndex];
        boolean isUUID = firstParameter.getType().equals(UUID.class);
        if (!isUUID) {
            throw new IllegalStateException(className + " first parameter must be UUID for" +
                    " user id.");
        }

        UUID userId = firstParamValue == null
                ? CurrentUser.getCurrentUser().getUserId()
                : (UUID) firstParamValue;
        params[firstParameterIndex] = userId;


        if (firstParamValue == null) log.info("Autofill user id to current userId.");


        return proceedingJoinPoint.proceed(params);
    }
}
