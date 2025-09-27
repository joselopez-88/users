package com.java.test.chakray.repository;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.java.test.chakray.entity.User;
import com.java.test.chakray.enums.RestrictionType;
import com.java.test.chakray.enums.UserField;
import com.java.test.chakray.service.cipher.EncryptionService;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final EncryptionService encryptionService;
    private final List<User> users;
    private static final String MADAGASCAR_TIME_ZONE = "Indian/Antananarivo";

    private static transient long addressIdCounter = 5;

    @Override
    public boolean save(User user) {
        user.setId(UUID.randomUUID());
        user.setPassword(encryptionService.encrypt(user.getPassword()));
        user.setCreateAt(ZonedDateTime.now(ZoneId.of(MADAGASCAR_TIME_ZONE)));
        user.getAddresses().forEach(address -> address.setId(++addressIdCounter));
        return users.add(user);
    }

    @Override
    public boolean update(UUID id, User user) {
        Optional<User> existingUserOpt = findById(id);
        if (existingUserOpt.isEmpty()) {
            throw new IllegalArgumentException("User with id " + id + " not found.");
        }
        User existingUser = existingUserOpt.get();

        existingUser.setEmail(user.getEmail());
        existingUser.setName(user.getName());
        existingUser.setPhone(user.getPhone());
        existingUser.setTaxId(user.getTaxId());
        existingUser.setPassword(encryptionService.encrypt(user.getPassword()));

        existingUser.setAddresses(user.getAddresses());
        existingUser.getAddresses().forEach(address -> address.setId(++addressIdCounter));

        delete(user.getId());
        return users.add(existingUser);
    }

    @Override
    public boolean delete(UUID id) {
        return users.removeIf(user -> user.getId().equals(id));
    }

    @Override
    public List<User> findAllByField(UserField fieldFilter, RestrictionType restriction, String fieldValue) {
        return users.stream()
                .filter(user -> applyRestriction(user, fieldFilter, restriction, fieldValue))
                .collect(Collectors.toList());
    }

    public List<User> findAllSortedByField(UserField field) {
        Comparator<User> comparator = switch (field) {
            case EMAIL -> Comparator.comparing(User::getEmail);
            case NAME -> Comparator.comparing(User::getName);
            case PHONE -> Comparator.comparing(User::getPhone);
            case TAX_ID -> Comparator.comparing(User::getTaxId);
            case ID -> Comparator.comparing(User::getId);
            case CREATED_AT -> Comparator.comparing(User::getCreateAt);
        };
        return users.stream().sorted(comparator).collect(Collectors.toList());
    }


    @Override
    public List<User> findAll() {
        return users;
    }

    @Override
    public Optional<User> findById(UUID id) {
        return users.stream().filter(user -> user.getId().equals(id)).findFirst();
    }

    private static boolean applyRestriction(User user, UserField field, RestrictionType restriction,
            String fieldValue) {
        if (user == null || fieldValue == null)
            return false;

        String fieldContent = switch (field) {
            case EMAIL -> user.getEmail();
            case NAME -> user.getName();
            case PHONE -> user.getPhone();
            case TAX_ID -> user.getTaxId();
            case ID -> user.getId().toString();
            case CREATED_AT -> user.getCreateAt().toString();
        };

        String fieldLower = fieldContent.toLowerCase();
        String valueLower = fieldValue.toLowerCase();

        return switch (restriction) {
            case CONTAINS -> fieldLower.contains(valueLower);
            case EQUALS -> fieldContent.equals(fieldValue);
            case STARTS_WITH -> fieldLower.startsWith(valueLower);
            case ENDS_WITH -> fieldLower.endsWith(valueLower);
        };
    }

}
