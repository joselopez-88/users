package com.java.test.chakray.model.filter;

import com.java.test.chakray.enums.RestrictionType;
import com.java.test.chakray.enums.UserField;

import lombok.Data;

@Data
public class UserFilter {
    private UserField field;
    private RestrictionType restriction;
    private String value;
}