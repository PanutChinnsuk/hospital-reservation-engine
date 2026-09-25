package com.panut.hospital_reservation_engine.infrastructure.exception;

import jakarta.persistence.OptimisticLockException;
import jakarta.persistence.PessimisticLockException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.dao.DeadlockLoserDataAccessException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.dao.PessimisticLockingFailureException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.util.HashMap;
import java.util.Map;


@RestControllerAdvice
public class CustomExceptionHandler {

    public ResponseEntity<Map<String, String>> errorResponse(HttpStatus s,
                                                             Throwable t,
                                                             HttpServletRequest r) {
        Map<String, String> errorList = new HashMap<>();

        errorList.put(s.name() + " : " + s.value(),
                t.getLocalizedMessage());

        t.printStackTrace();

        errorList.put("URI", r.getRequestURI().toString());
        errorList.put("URL", r.getRequestURL().toString());
        errorList.put("ExceptionClass", t.getClass().getSimpleName());



        return new ResponseEntity<Map<String,String>>(errorList, s);

    }

    @ExceptionHandler({Forbidden.class, InvalidCredential.class,
    BusinessException.class})
    public ResponseEntity<Map<String,String>> forbiddenHandler(Exception exception,
                                                               HttpServletRequest r) {
        return errorResponse(HttpStatus.FORBIDDEN, exception, r);
    }

    @ExceptionHandler(Unauthorized.class)
    public ResponseEntity<Map<String,String>> unauthorizedHandler(Unauthorized unauthorized,
                                                               HttpServletRequest r) {
        return errorResponse(HttpStatus.UNAUTHORIZED, unauthorized, r);
    }

    @ExceptionHandler(NotFound.class)
    public ResponseEntity<Map<String,String>> notFoundHandler(NotFound notFound,
                                                                  HttpServletRequest r) {
        return errorResponse(HttpStatus.NOT_FOUND, notFound, r);
    }

    @ExceptionHandler({AuthenticationAttemptsExceeded.class,
    RateLimitExceeded.class})
    public ResponseEntity<Map<String,String>> tooManyRequestHandler(Exception exception,
                                                              HttpServletRequest r) {
        return errorResponse(HttpStatus.TOO_MANY_REQUESTS, exception, r);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String,String>> requestException(Exception exception,
                                                                    HttpServletRequest r) {
        return errorResponse(HttpStatus.INTERNAL_SERVER_ERROR, exception, r);
    }







    @ExceptionHandler({OptimisticLockException.class,
            OptimisticLockingFailureException.class,
            PessimisticLockingFailureException.class,
            PessimisticLockException.class,
            DeadlockLoserDataAccessException.class})
    public ResponseEntity<Map<String,String>> dataAccessHandler(Exception exception,
                                                                  HttpServletRequest r) {
        return errorResponse(HttpStatus.CONFLICT, exception, r);
    }


}
