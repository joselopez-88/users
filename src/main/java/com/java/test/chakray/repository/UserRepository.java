package com.java.test.chakray.repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import com.java.test.chakray.entity.User;
import com.java.test.chakray.enums.RestrictionType;
import com.java.test.chakray.enums.UserField;

public interface UserRepository {
    boolean save(User user);
    boolean update(UUID id,User user);
    boolean delete(UUID id);
    List<User> findAllByField(UserField fieldFilter, RestrictionType restriction, String fieldValue);
    List<User> findAllSortedByField(UserField field);
    List<User> findAll();
    Optional<User> findById(UUID id);
    boolean validateCredentials(String taxId, String password);
}
