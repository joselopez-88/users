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
        String[] parts = splitThreeParts(source.trim());

        UserFilter dto = new UserFilter();
        dto.setField(UserField.fromValue(parts[0].toUpperCase()));
        dto.setRestriction(RestrictionType.fromValue(parts[1].toUpperCase()));
        dto.setValue(parts[2]);
        return dto;
    }

    char SEPARATOR = ' ';
    private String[] splitThreeParts(String source) {
        String[] parts = new String[3];

        int first = source.indexOf(SEPARATOR);
        if (first == -1) {
            parts[0] = source;
            parts[1] = "";
            parts[2] = "";
        } else {
            int second = source.indexOf(SEPARATOR, first + 1);
            if (second == -1) {
                parts[0] = source.substring(0, first);
                parts[1] = source.substring(first + 1);
                parts[2] = "";
            } else {
                parts[0] = source.substring(0, first);
                parts[1] = source.substring(first + 1, second);
                parts[2] = source.substring(second + 1);
            }
        }
        return parts;
    }
}