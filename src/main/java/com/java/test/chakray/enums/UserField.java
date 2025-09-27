package com.java.test.chakray.enums;

public enum UserField {
    EMAIL("email"),
    NAME("name"),
    PHONE("phone"),
    TAX_ID("taxId"),
    ID("id"),
    CREATED_AT("create_at");

    private final String value;

    UserField(String value) {
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    public static UserField fromValue(String value) {
        for (UserField field : values()) {
            if (field.value.equalsIgnoreCase(value)) {
                return field;
            }
        }
        throw new IllegalArgumentException("Unknown field: " + value);
    }
}

