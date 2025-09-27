package com.java.test.chakray.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

@Data
public class LoginRequest {
    
    @NotBlank(message = "Tax ID is mandatory")
        @Pattern(
        regexp = "^[A-ZÑ&]{3,4}\\d{6}[A-Z0-9]{3}$",
        message = "The tax ID format is invalid."
    )
    private final String taxId;

    @NotBlank(message = "Password is mandatory")
    private final String password;

}

