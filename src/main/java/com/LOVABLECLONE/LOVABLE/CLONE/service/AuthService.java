package com.LOVABLECLONE.LOVABLE.CLONE.service;

import com.LOVABLECLONE.LOVABLE.CLONE.dto.auth.AuthResponse;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.auth.LoginRequest;
import com.LOVABLECLONE.LOVABLE.CLONE.dto.auth.SignupRequest;

public interface AuthService {
    AuthResponse signup(SignupRequest request);

    AuthResponse login(LoginRequest request);
}
