package com.lab.iam.service;

import com.lab.iam.dto.UserCreateRequest;
import com.lab.iam.dto.UserResponse;
import com.lab.iam.dto.UserUpdateRequest;
import com.lab.iam.entity.User;
import com.lab.iam.enums.UserStatus;
import com.lab.iam.exception.ResourceNotFoundException;
import com.lab.iam.mapper.UserMapper;
import com.lab.iam.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final PasswordEncoder passwordEncoder;
    private final EventLogService eventLogService;

    @Autowired
    public UserServiceImpl(UserRepository userRepository, UserMapper userMapper, PasswordEncoder passwordEncoder, EventLogService eventLogService) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.passwordEncoder = passwordEncoder;
        this.eventLogService = eventLogService;
    }

    @Override
    public UserResponse createUser(UserCreateRequest userCreateRequest) {
        if (userRepository.existsByEmail(userCreateRequest.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }
        if (userRepository.existsByIdentityNumber(userCreateRequest.getIdentityNumber())) {
            throw new IllegalArgumentException("Identity number already exists");
        }
        if (userRepository.existsByPhoneNumber(userCreateRequest.getPhoneNumber())) {
            throw new IllegalArgumentException("Phone number already exists");
        }

        User user = userMapper.toUser(userCreateRequest);
        user.setPassword(passwordEncoder.encode(userCreateRequest.getPassword()));
        user.setStatus(UserStatus.ACTIVE);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        User savedUser = userRepository.save(user);
        eventLogService.createLog("User created: " + savedUser.getEmail(), savedUser.getId());
        return userMapper.toUserResponse(savedUser);
    }

    @Override
    public Page<UserResponse> getAllUsers(Pageable pageable) {
        return userRepository.findAll(pageable).map(userMapper::toUserResponse);
    }

    @Override
    public UserResponse getUserById(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        return userMapper.toUserResponse(user);
    }

    @Override
    public UserResponse updateUser(UUID id, UserUpdateRequest userUpdateRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        userMapper.updateUserFromDto(userUpdateRequest, user);
        user.setUpdatedAt(LocalDateTime.now());

        User updatedUser = userRepository.save(user);
        eventLogService.createLog("User updated: " + updatedUser.getEmail(), updatedUser.getId());
        return userMapper.toUserResponse(updatedUser);
    }

    @Override
    public void deleteUser(UUID id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
        user.setStatus(UserStatus.DEACTIVATED);
        userRepository.save(user);
        eventLogService.createLog("User deactivated: " + user.getEmail(), user.getId());
    }

    @Override
    public void changePassword(UUID id, com.lab.iam.dto.ChangePasswordRequest changePasswordRequest) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));

        if (!passwordEncoder.matches(changePasswordRequest.getOldPassword(), user.getPassword())) {
            throw new IllegalArgumentException("Incorrect old password");
        }

        user.setPassword(passwordEncoder.encode(changePasswordRequest.getNewPassword()));
        userRepository.save(user);
        eventLogService.createLog("User changed password: " + user.getEmail(), user.getId());
    }
}
