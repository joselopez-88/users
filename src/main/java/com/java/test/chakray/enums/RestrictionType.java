package com.java.test.chakray.enums;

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

    public static RestrictionType fromValue(String code) {
        for (RestrictionType r : values()) {
            if (r.code.equalsIgnoreCase(code)) {
                return r;
            }
        }
        throw new IllegalArgumentException("Unknown restriction: " + code);
    }
}

