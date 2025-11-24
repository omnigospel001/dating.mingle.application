package com.dating.mingle.services;

public interface EmailService {
    void sendVerificationEmail(String userEmail, String token);
}

