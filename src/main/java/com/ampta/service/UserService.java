package com.ampta.service;

import com.ampta.dto.UserRequest;
import com.ampta.dto.UserResponse;

import java.util.List;

public interface UserService {
    UserResponse createUser(UserRequest request);
    List<UserResponse> findAllUsers();
    UserResponse findUserById(String userId);
    UserResponse updateUser(String userId, UserRequest request);
    void deleteUserById(String userId);
}
