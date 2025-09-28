package com.java.test.chakray.mapper;

import java.util.Set;

import org.springframework.stereotype.Component;

import com.java.test.chakray.entity.Address;
import com.java.test.chakray.model.dto.request.AddressRequest;
import com.java.test.chakray.model.dto.response.AddressResponse;

@Component
public class AddressMapper {
    Address mapToAddress(AddressRequest addressRequest){
        return Address.createAddress(
            addressRequest.getName(),
            addressRequest.getStreet(),
            addressRequest.getCountryCode()
        );
    }

    AddressResponse mapToAddressResponse(Address address){
        return new AddressResponse(
            address.getId(),
            address.getName(),
            address.getStreet(),
            address.getCountryCode()
        );
    }

    Set<Address> mapToAddressSet(Set<AddressRequest> addressRequests){
        return addressRequests.stream()
            .map(this::mapToAddress)
            .collect(java.util.stream.Collectors.toSet());
    }

    Set<AddressResponse> mapToAddressResponseSet(Set<Address> addresses){
        return addresses.stream()
            .map(this::mapToAddressResponse)
            .collect(java.util.stream.Collectors.toSet());
    }
}
