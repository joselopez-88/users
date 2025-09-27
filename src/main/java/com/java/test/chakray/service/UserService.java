package com.java.test.chakray.service;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.java.test.chakray.entity.User;
import com.java.test.chakray.enums.RestrictionType;
import com.java.test.chakray.enums.UserField;
import com.java.test.chakray.mapper.UserMapper;
import com.java.test.chakray.model.dto.request.UserRequest;
import com.java.test.chakray.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    
    public boolean save(UserRequest userRequest){
        User user = userMapper.mapToUser(userRequest);
        return userRepository.save(user);
    }
    public boolean update(UUID id,UserRequest userRequest){
        User user = userMapper.mapToUser(userRequest);
        return userRepository.update(id, user);
    }

    public boolean delete(UUID id){
        return userRepository.delete(id);
    }
    public List<User> findAllByField(UserField fieldFilter, RestrictionType restriction, String fieldValue){
        return userRepository.findAllByField(fieldFilter, restriction, fieldValue);
    }

    public List<User> findAllSortedByField(UserField field){
        return userRepository.findAllSortedByField(field);
    
    }
    public List<User> findAll(){
        return userRepository.findAll();
    }
    public Optional<User> findById(UUID id){
        return userRepository.findById(id);
    }
}

