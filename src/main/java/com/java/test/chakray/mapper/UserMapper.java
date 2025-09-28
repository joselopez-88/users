package com.java.test.chakray.mapper;

import org.springframework.stereotype.Component;

import com.java.test.chakray.entity.User;
import com.java.test.chakray.model.dto.request.UserRequest;
import com.java.test.chakray.model.dto.response.UserResponse;
import com.java.test.chakray.util.DateTimeUtils;

import lombok.RequiredArgsConstructor;
@Component
@RequiredArgsConstructor
public class UserMapper {

    private final AddressMapper addressMapper;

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

    public UserResponse mapToUserResponse(User user){
        return new UserResponse(
            user.getId(),
            user.getEmail(),
            user.getName(),
            user.getPhone(),
            user.getTaxId(),
            DateTimeUtils.getFormattedDate(user.getCreatedAt()),
            addressMapper.mapToAddressResponseSet(user.getAddresses())
        );

    }

}