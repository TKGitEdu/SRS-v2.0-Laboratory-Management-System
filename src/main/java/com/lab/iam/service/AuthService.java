package com.lab.iam.service;

import com.lab.iam.dto.LoginRequest;
import com.lab.iam.dto.LoginResponse;

public interface AuthService {
    LoginResponse login(LoginRequest loginRequest);
    void logout();
    void forgotPassword(String email);
}
