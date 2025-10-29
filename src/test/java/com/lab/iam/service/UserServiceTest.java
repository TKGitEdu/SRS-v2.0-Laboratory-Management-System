package com.lab.iam.service;

import com.lab.iam.dto.UserCreateRequest;
import com.lab.iam.dto.UserResponse;
import com.lab.iam.entity.User;
import com.lab.iam.enums.UserStatus;
import com.lab.iam.mapper.UserMapper;
import com.lab.iam.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private UserMapper userMapper;

    @Mock
    private PasswordEncoder passwordEncoder;

    @Mock
    private EventLogService eventLogService;

    @InjectMocks
    private UserServiceImpl userService;

    private UserCreateRequest userCreateRequest;
    private User user;
    private UserResponse userResponse;

    @BeforeEach
    void setUp() {
        userCreateRequest = new UserCreateRequest();
        userCreateRequest.setEmail("test@test.com");
        userCreateRequest.setPassword("password");

        user = new User();
        user.setEmail("test@test.com");
        user.setPassword("encodedPassword");
        user.setStatus(UserStatus.ACTIVE);
        user.setCreatedAt(LocalDateTime.now());
        user.setUpdatedAt(LocalDateTime.now());

        userResponse = new UserResponse();
        userResponse.setEmail("test@test.com");
    }

    @Test
    void createUser() {
        when(userRepository.existsByEmail(any())).thenReturn(false);
        when(userRepository.existsByIdentityNumber(any())).thenReturn(false);
        when(userRepository.existsByPhoneNumber(any())).thenReturn(false);
        when(userMapper.toUser(any(UserCreateRequest.class))).thenReturn(user);
        when(passwordEncoder.encode(any())).thenReturn("encodedPassword");
        when(userRepository.save(any(User.class))).thenReturn(user);
        when(userMapper.toUserResponse(any(User.class))).thenReturn(userResponse);

        UserResponse createdUser = userService.createUser(userCreateRequest);

        assertEquals("test@test.com", createdUser.getEmail());
    }
}
