package com.ampta.controller;

import com.ampta.dto.ApiResponse;
import com.ampta.dto.UserRequest;
import com.ampta.dto.UserResponse;
import com.ampta.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/users")
@Slf4j
public class UserController {
    private final UserService userService;

    @PostMapping
    public ResponseEntity<?> createUser(@Valid @RequestBody UserRequest request) {
        log.info("REST request to create user: {}", request.getUsername());
        UserResponse response = userService.createUser(request);
        return new ResponseEntity<>(
                new ApiResponse<>(true, "User created successfully", response), HttpStatus.CREATED
        );
    }

    @GetMapping
    public ResponseEntity<?> getAllUsers() {
        log.info("REST request to get all users");
        List<UserResponse> response = userService.findAllUsers();
        return ResponseEntity.ok(new ApiResponse<>(true, "Users retrieved successfully", response));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getUserById(@PathVariable String id) {
        log.info("REST request for get user by ID: {}", id);
        UserResponse response = userService.findUserById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Users retrieved successfully", response));
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> updateUser(@PathVariable String id, @Valid @RequestBody UserRequest request) {
        log.info("REST request to update user with ID: {}", id);
        UserResponse response = userService.updateUser(id, request);
        return ResponseEntity.ok(new ApiResponse<>(true, "Users updated successfully", response));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable String id) {
        log.info("REST request to delete user with ID: {}", id);
        userService.deleteUserById(id);
        return ResponseEntity.ok(new ApiResponse<>(true, "Users deleted successfully", null));
    }
}
