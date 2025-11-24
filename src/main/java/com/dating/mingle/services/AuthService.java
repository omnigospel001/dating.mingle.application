package com.dating.mingle.services;

import com.dating.mingle.requests.LoginRequest;
import com.dating.mingle.requests.RegisterRequest;
import com.dating.mingle.responses.AuthResponse;

public interface AuthService {
    AuthResponse login(LoginRequest req);
    void register(RegisterRequest req);
    void confirmEmail(String token);
}

