package com.java.test.chakray.enums;

import com.java.test.chakray.exception.error.InvalidUserArgumentException;

public enum RestrictionType {
    CONTAINS("co"),
    EQUALS("eq"),
    STARTS_WITH("sw"),
    ENDS_WITH("ew");

    private final String code;

    RestrictionType(String code) {
        this.code = code;
    }

    public String getCode() {
        return code;
    }

    public static RestrictionType from(String value) {
        try {
            return RestrictionType.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidUserArgumentException("restriction", value);
        }
    }
}

