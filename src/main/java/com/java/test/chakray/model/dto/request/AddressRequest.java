package com.java.test.chakray.model.dto.request;

import com.java.test.chakray.enums.CountryCode;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddressRequest {
    @NotBlank(message = "Name is mandatory")
    private final String name;
    @NotBlank(message = "Street is mandatory")
    private final String street;
    @NotBlank(message = "City is mandatory")
    private final CountryCode countryCode;
}

