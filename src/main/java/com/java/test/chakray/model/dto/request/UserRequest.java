package com.java.test.chakray.model.dto.request;

import java.util.Set;

import com.java.test.chakray.validation.annotation.PhoneNumberFormat;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;
import lombok.ToString;

@Data
public class UserRequest {

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Invalid email format")
    private final String email;

    @NotBlank(message = "Name is mandatory")
    private final String name;

    @NotBlank(message = "Phone is mandatory")
    @PhoneNumberFormat
    private final String phone;

    @NotBlank(message = "Password is mandatory")
    private final String password;

    @NotBlank(message = "Tax ID is mandatory")
        @Pattern(
        regexp = "^[A-ZÑ&]{3,4}\\d{6}[A-Z0-9]{3}$",
        message = "The tax ID format is invalid."
    )
    private final String taxId;

    @ToString.Exclude
    private Set<AddressRequest> addresses;

}
