package com.chirag.projects.softlaunch_backend.service;

import com.chirag.projects.softlaunch_backend.dto.auth.AuthResponse;
import com.chirag.projects.softlaunch_backend.dto.auth.LoginRequest;
import com.chirag.projects.softlaunch_backend.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
