package com.java.test.chakray.model.dto.response;

import com.java.test.chakray.enums.CountryCode;

import lombok.Data;
@Data
public class AddressResponse {
    private final long id;
    private final String name;
    private final String street;
    private final CountryCode countryCode;
    
}
