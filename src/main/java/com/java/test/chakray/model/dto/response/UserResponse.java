package com.java.test.chakray.model.dto.response;

import java.util.Set;
import java.util.UUID;


import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.ToString;
@Data
@RequiredArgsConstructor
public class UserResponse {
    private final UUID id;
    
    private final String email;
    private final String name;
    private final String phone;
    private final String taxId;
    private final String createdAt;

    @ToString.Exclude
    private final Set<AddressResponse> addresses;
}
