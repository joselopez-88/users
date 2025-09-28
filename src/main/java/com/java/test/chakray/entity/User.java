package com.java.test.chakray.entity;



import java.time.ZonedDateTime;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@Builder
@EqualsAndHashCode(of = {"id", "email", "phone", "taxId"})
public class User {

    private UUID id;
    private String email;
    private String name;
    private String phone;
    private String password;
    private String taxId;
    private ZonedDateTime createdAt;

    @ToString.Exclude
    private Set<Address> addresses;

    public static User createUser(String email, String name, String phone, String password, String taxId, Set<Address> addresses) {
        return User.builder()
                .email(email)
                .name(name)
                .phone(phone)
                .password(password)
                .taxId(taxId)
                .addresses(addresses != null ? addresses : new HashSet<>())
                .build();
    }

    public void addAddress(Address address) {
        this.addresses.add(address);
    }

}

