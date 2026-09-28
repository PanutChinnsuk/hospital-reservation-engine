package com.panut.hospital_reservation_engine.infrastructure.aop.aspects;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.reflect.MethodSignature;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.lang.reflect.Parameter;


@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class AspectParamGetter {


    public static Method getMethod(ProceedingJoinPoint jp) {
        MethodSignature methodSignature = (MethodSignature) jp.getSignature();
        Method method = methodSignature.getMethod();


        return method;
    }

    public static Parameter[] getParameters(ProceedingJoinPoint jp) {
        MethodSignature methodSignature = (MethodSignature) jp.getSignature();
        Method method = methodSignature.getMethod();


        return method.getParameters();
    }



    private static <T> T handleCurrentParameter(Class<T> expectedClass,
                                                Class<? extends Annotation> expectedAnnotation,
                                                Parameter currentParameter,
                                                Object currentValue) {
        if (currentParameter.isAnnotationPresent(expectedAnnotation)) {
            if (currentValue == null) return null;
            if (expectedClass.isInstance(currentValue)) return expectedClass
                    .cast(currentValue);
        }

        return null;
    }




    public static <T> T getExpectedParameter(Class<T> expectedClazz,
                                             Class<? extends Annotation> expectedAnnotation,
                                             ProceedingJoinPoint jp) {
        Object[] paramValues = jp.getArgs();
        Parameter[] parameters = getParameters(jp);

        if (parameters.length <= 0) {
            throw new IllegalStateException("Required at least 1 parameter in method.");
        }

        for (int paramIndex = 0; paramIndex < parameters.length; paramIndex++) {
            Parameter currentParameter = parameters[paramIndex];
            Object currentValue = paramValues[paramIndex];


            T expecting = handleCurrentParameter(expectedClazz,
                    expectedAnnotation,
                    currentParameter,
                    currentValue);

            if (expecting != null) return expecting;
        }


        return null;
    }

}
