package com.java.test.chakray.validation.validator;

import com.java.test.chakray.enums.CountryCode;
import com.java.test.chakray.validation.annotation.PhoneNumberFormat;

import jakarta.validation.ConstraintValidator;
import jakarta.validation.ConstraintValidatorContext;

public class PhoneNumberFormatValidator implements ConstraintValidator<PhoneNumberFormat, String> {

    @Override
    public boolean isValid(String value, ConstraintValidatorContext context) {
        // Validar que el valor no sea nulo o vacío
        if (value == null || value.isEmpty()) {
            return false; // 
        }

        //  Caso 1: número local sin código de país (exactamente 10 dígitos)
        if (value.matches("\\d{10}")) {
            return true;
        }

        // Caso 2: número con prefijo de país válido del enum
        return CountryCode.startsWithValidCode(value);
    }
}
