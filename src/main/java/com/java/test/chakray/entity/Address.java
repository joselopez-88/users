package com.java.test.chakray.entity;

import com.java.test.chakray.enums.CountryCode;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@Builder
@EqualsAndHashCode(of = {"name", "street", "countryCode"})
public class Address {
    
    private long id;
    private String name;
    private String street;
    private CountryCode countryCode;
    
    public static Address createAddress(String name, String street, CountryCode countryCode) {
        return Address.builder()
                .name(name)
                .street(street)
                .countryCode(countryCode)
                .build();
    }
    
}
