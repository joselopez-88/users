package com.java.test.chakray.enums;

import com.java.test.chakray.exception.error.InvalidUserArgumentException;

public enum UserField {
    EMAIL("email"),
    NAME("name"),
    PHONE("phone"),
    TAX_ID("tax_id"),
    ID("id"),
    CREATED_AT("created_at");

    private final String value;

    UserField(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static UserField from(String value) {
        try {
            return UserField.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidUserArgumentException("field", value);
        }
    }
}
