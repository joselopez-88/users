package com.java.test.chakray.mapper;

import org.springframework.stereotype.Component;

import com.java.test.chakray.entity.User;
import com.java.test.chakray.model.dto.request.UserRequest;

import lombok.RequiredArgsConstructor;
@Component
@RequiredArgsConstructor
public class UserMapper {

    private AddressMapper addressMapper;

    public User mapToUser(UserRequest userRequest){
        
        return User.createUser(
            userRequest.getEmail(),
            userRequest.getName(),
            userRequest.getPhone(),
            userRequest.getPassword(),
            userRequest.getTaxId(),
            addressMapper.mapToAddressSet(userRequest.getAddresses())
        );
    }

}