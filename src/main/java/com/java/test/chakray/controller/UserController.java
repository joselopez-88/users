package com.java.test.chakray.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.UUID;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.java.test.chakray.entity.User;
import com.java.test.chakray.enums.RestrictionType;
import com.java.test.chakray.enums.UserField;
import com.java.test.chakray.model.dto.request.LoginRequest;
import com.java.test.chakray.model.dto.request.UserRequest;
import com.java.test.chakray.model.dto.response.BaseResponse;
import com.java.test.chakray.model.filter.UserFilter;
import com.java.test.chakray.service.UserService;
import com.java.test.chakray.service.cipher.EncryptionService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;



@RestController
@Validated
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService userService;
    private final EncryptionService encryptionService;

    @GetMapping("/sort")
    public List<User> showUsersSortedByField(@RequestParam(name = "sortedBy", defaultValue = "id") String sortedBy) {
        UserField field = UserField.valueOf(sortedBy.toUpperCase());
        return userService.findAllSortedByField(field);
    }

    @GetMapping("/filter")
    public List<User> showUsersFilterByField(@RequestParam("filter") UserFilter filter) {
        return userService.findAllByField(filter.getField(), filter.getRestriction(), filter.getValue());
    }

    @PostMapping
    public ResponseEntity<BaseResponse> saveUser(@Valid @RequestBody UserRequest userRequest) {
        userService.save(userRequest);
        return ResponseEntity
            .status(HttpStatus.CREATED)
            .body(BaseResponse.builder()
                .status("success")
                .code(HttpStatus.CREATED.value())
                .message("User created successfully")
                .build());
    }

    @PatchMapping("/{id}")
    public ResponseEntity<BaseResponse> updateUser(@RequestParam(name = "id") UUID id, @Valid @RequestBody UserRequest userRequest) {
        userService.update(id, userRequest);
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(BaseResponse.builder()
                .status("success")
                .code(HttpStatus.OK.value())
                .message("User updated successfully")
                .build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<BaseResponse> deleteUser(@RequestParam(name = "id") UUID id) {
        userService.delete(id);
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(BaseResponse.builder()
                .status("success")
                .code(HttpStatus.OK.value())
                .message("User deleted successfully")
                .build());
    }

    @PostMapping("login")
    public ResponseEntity<BaseResponse> login(@RequestBody LoginRequest credentials) {
        userService.findAllByField(UserField.TAX_ID, RestrictionType.EQUALS, credentials.getTaxId())
            .stream()
            .filter(user -> user.getPassword().equals(encryptionService.encrypt(credentials.getPassword())))
            .findFirst()
            .orElseThrow(() -> new IllegalArgumentException("Invalid tax ID or password"));
        
        return ResponseEntity
            .status(HttpStatus.OK)
            .body(BaseResponse.builder()
                .status("success")
                .code(HttpStatus.OK.value())
                .message("Login successful")
                .build());
    }
    
    

}

