package com.panut.hospital_reservation_engine.infrastructure.aop.aspects;

import com.panut.hospital_reservation_engine.application.CurrentUser;
import com.panut.hospital_reservation_engine.application.backend.users.sessions.twofactors.grantedaction.service.GrantedVerifiedActionService;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.grantedverifiedaction.ConsumeGrantedVerifiedUserAction;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.param.OptionalUserId;
import com.panut.hospital_reservation_engine.infrastructure.aop.anno.param.TwoFactorToken;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.core.MethodParameter;
import org.springframework.stereotype.Component;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.UUID;


record RequiredParameters(UUID currentUserId,
                          String twoFactorToken) {}


@Component
@Aspect
public class ConsumeGrantedVerifiedUserActionAspect {
    private final GrantedVerifiedActionService grantedVerifiedActionService;

    public ConsumeGrantedVerifiedUserActionAspect(GrantedVerifiedActionService grantedVerifiedActionService) {
        this.grantedVerifiedActionService = grantedVerifiedActionService;
    }

    private RequiredParameters getRequiredParameters(ProceedingJoinPoint jp) {
        Object[] params = jp.getArgs();

        MethodSignature methodSignature = (MethodSignature) jp.getSignature();
        Method method = methodSignature.getMethod();
        Parameter[] parameters = method.getParameters();

        UUID currentUserId = null;
        String twoFactorToken = null;

        for (int paramIndex = 0; paramIndex < params.length; paramIndex++) {
            if (currentUserId != null && twoFactorToken != null) {
                break;
            }
            Object currentParameterValue = params[paramIndex];
            Parameter currentParameter = parameters[paramIndex];


            if (currentParameter.isAnnotationPresent(OptionalUserId.class) &&
            currentParameterValue instanceof UUID userId) {
                currentUserId = CurrentUser.getCurrentUserId(userId);
            }

            if (currentParameter.isAnnotationPresent(TwoFactorToken.class) &&
            currentParameterValue instanceof String token) {
                twoFactorToken = token;
            }



        }

        if (currentUserId == null) {
            throw new IllegalStateException("Method parameter does not have" +
                    " user id provided with its required annotation.");
        }

        if (twoFactorToken == null) {
            throw new IllegalStateException("Method parameter does not have" +
                    " two factor token provided with its required annotation.");
        }

        return new RequiredParameters(currentUserId, twoFactorToken);
    }

    @Around("@annotation(anno)")
    public Object autoConsumeIfUserEmailIsVerified(ProceedingJoinPoint joinPoint,
                                                   ConsumeGrantedVerifiedUserAction anno) throws Throwable {
        RequiredParameters required = getRequiredParameters(joinPoint);

        grantedVerifiedActionService.consumeIfUserHasVerifiedEmail(
                required.currentUserId(),
                anno.value(),
                required.twoFactorToken()
        );


        return joinPoint.proceed();
    }

}
