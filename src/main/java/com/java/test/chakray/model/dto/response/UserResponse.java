package com.java.test.chakray.model.dto.response;

import java.time.ZonedDateTime;
import java.util.Set;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.java.test.chakray.model.dto.request.AddressRequest;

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
    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy HH:mm", timezone = "Indian/Antananarivo")
    private final ZonedDateTime createAt;

    @ToString.Exclude
    private Set<AddressRequest> addresses;
}
