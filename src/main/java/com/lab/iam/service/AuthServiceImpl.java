package com.lab.iam.service;

import com.lab.iam.dto.LoginRequest;
import com.lab.iam.dto.LoginResponse;
import com.lab.iam.entity.User;
import com.lab.iam.mapper.UserMapper;
import com.lab.iam.repository.UserRepository;
import com.lab.iam.security.JwtTokenProvider;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final EventLogService eventLogService;

    @Autowired
    public AuthServiceImpl(AuthenticationManager authenticationManager, JwtTokenProvider tokenProvider, UserRepository userRepository, UserMapper userMapper, EventLogService eventLogService) {
        this.authenticationManager = authenticationManager;
        this.tokenProvider = tokenProvider;
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.eventLogService = eventLogService;
    }

    @Override
    public LoginResponse login(LoginRequest loginRequest) {
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        loginRequest.getEmail(),
                        loginRequest.getPassword()
                )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);

        String jwt = tokenProvider.generateToken(authentication);
        User user = userRepository.findByEmail(loginRequest.getEmail()).get();
        eventLogService.createLog("User logged in: " + user.getEmail(), user.getId());
        return new LoginResponse(jwt, userMapper.toUserResponse(user));
    }

    @Override
    public void logout() {
        // TODO: Implement token invalidation strategy (e.g., blocklist)
    }

    @Override
    public void forgotPassword(String email) {
        // TODO: Implement password reset logic (e.g., send email with reset link)
    }
}
