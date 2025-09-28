package com.java.test.chakray.model.filter;

import org.springframework.core.convert.converter.Converter;
import org.springframework.lang.NonNull;
import org.springframework.stereotype.Component;

import com.java.test.chakray.enums.RestrictionType;
import com.java.test.chakray.enums.UserField;

@Component
public class UserFilterConverter implements Converter<String, UserFilter> {
    
    @Override
    public UserFilter convert(@NonNull String source) {
        String[] parts = source.trim().split(" ");
        if (parts.length != 3) {
            throw new IllegalArgumentException("Filter must have format field+restriction+value");
        }
        UserFilter dto = new UserFilter();
        dto.setField(UserField.fromValue(parts[0].toUpperCase()));
        dto.setRestriction(RestrictionType.fromValue(parts[1].toUpperCase()));
        dto.setValue(parts[2]);
        return dto;
    }
}