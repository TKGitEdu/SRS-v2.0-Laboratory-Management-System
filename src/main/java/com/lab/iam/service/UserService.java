package com.lab.iam.service;

import com.lab.iam.dto.UserCreateRequest;
import com.lab.iam.dto.UserResponse;
import com.lab.iam.dto.UserUpdateRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.UUID;

public interface UserService {
    UserResponse createUser(UserCreateRequest userCreateRequest);
    Page<UserResponse> getAllUsers(Pageable pageable);
    UserResponse getUserById(UUID id);
    UserResponse updateUser(UUID id, UserUpdateRequest userUpdateRequest);
    void deleteUser(UUID id);
    void changePassword(UUID id, com.lab.iam.dto.ChangePasswordRequest changePasswordRequest);
}
