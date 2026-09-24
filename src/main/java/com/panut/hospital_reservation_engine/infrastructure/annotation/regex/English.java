package com.panut.hospital_reservation_engine.infrastructure.annotation.regex;


import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.FIELD)
@Constraint(validatedBy = {})
@NotBlank
@Pattern(regexp = "^[a-zA-Z0-9?$%#()+/_\\\\@&!<>{}*-]+$")
public @interface English {
    String message() default "Invalid strings.";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}
