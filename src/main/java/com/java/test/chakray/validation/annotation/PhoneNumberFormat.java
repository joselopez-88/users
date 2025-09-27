package com.java.test.chakray.validation.annotation;

import jakarta.validation.Constraint;
import jakarta.validation.Payload;
import java.lang.annotation.*;

import com.java.test.chakray.validation.validator.PhoneNumberFormatValidator;

@Documented
@Constraint(validatedBy = PhoneNumberFormatValidator.class)
@Target({ ElementType.FIELD })
@Retention(RetentionPolicy.RUNTIME)
public @interface PhoneNumberFormat {
    String message() default "Invalid phone number format (must be 10 digits, with or without valid country code)";
    Class<?>[] groups() default {};
    Class<? extends Payload>[] payload() default {};
}

