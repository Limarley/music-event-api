package com.musicevents.api.service;

import com.musicevents.api.dto.request.LoginRequest;
import com.musicevents.api.dto.request.RegisterRequest;
import com.musicevents.api.dto.response.AuthResponse;

public interface AuthService {

    AuthResponse register(RegisterRequest request);

    AuthResponse login(LoginRequest request);
}
