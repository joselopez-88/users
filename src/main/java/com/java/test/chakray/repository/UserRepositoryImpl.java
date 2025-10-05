package com.java.test.chakray.repository;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

import org.springframework.stereotype.Repository;

import com.java.test.chakray.entity.User;
import com.java.test.chakray.enums.RestrictionType;
import com.java.test.chakray.enums.UserField;
import com.java.test.chakray.exception.error.ResourceNotFoundException;
import com.java.test.chakray.exception.error.UserAlreadyExistsException;
import com.java.test.chakray.service.cipher.EncryptionService;
import com.java.test.chakray.util.DateTimeUtils;

import lombok.RequiredArgsConstructor;

@Repository
@RequiredArgsConstructor
public class UserRepositoryImpl implements UserRepository {

    private final EncryptionService encryptionService;
    private final List<User> users;

    private static transient long addressIdCounter = 5;

    @Override
    public boolean save(User user) {
        if (findByTaxId(user.getTaxId().trim()).isPresent()) {
            throw new UserAlreadyExistsException(user.getTaxId().toString());
        }
        user.setId(UUID.randomUUID());
        user.setPassword(encryptionService.encrypt(user.getPassword().trim()));
        user.setCreatedAt(DateTimeUtils.getNowInMadagascarZonedDateTime());
        user.getAddresses().forEach(address -> address.setId(++addressIdCounter));
        return users.add(user);
    }

    private Optional<User> findByTaxId(String taxId) {
        return users.stream().filter(user -> user.getTaxId().equals(taxId)).findFirst();
    }

    @Override
    public boolean update(UUID id, User user) {
        
        Optional<User> existingUserOpt = findById(id);
        if (existingUserOpt.isEmpty()) {
            throw new ResourceNotFoundException("User", "id", id.toString());
        }

        Optional<User> existUserTaxId = findByTaxId(user.getTaxId().trim());
        if (existUserTaxId.isPresent() && !existUserTaxId.get().getId().equals(id)) {
            throw new UserAlreadyExistsException(user.getTaxId().toString());
        }
        
        User existingUser = existingUserOpt.get();

        existingUser.setEmail(user.getEmail().trim());
        existingUser.setName(user.getName().trim());
        existingUser.setPhone(user.getPhone().trim());
        existingUser.setTaxId(user.getTaxId().trim());

        existingUser.setPassword(encryptionService.encrypt(user.getPassword().trim()));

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
            case CREATED_AT -> Comparator.comparing(User::getCreatedAt);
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
            case CREATED_AT -> DateTimeUtils.getFormattedDate(user.getCreatedAt());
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

    @Override
    public boolean validateCredentials(String taxId, String password) {
        String encryptedPassword = encryptionService.encrypt(password.trim());
        return users.stream()
            .anyMatch(user -> user.getTaxId().equals(taxId.trim()) && user.getPassword().equals(encryptedPassword));
    }

}
