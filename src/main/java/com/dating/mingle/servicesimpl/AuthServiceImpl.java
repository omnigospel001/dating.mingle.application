package com.dating.mingle.servicesimpl;

import com.dating.mingle.entities.User;
import com.dating.mingle.entities.VerificationToken;
import com.dating.mingle.enums.Role;
import com.dating.mingle.repositories.UserRepository;
import com.dating.mingle.repositories.VerificationTokenRepository;
import com.dating.mingle.requests.LoginRequest;
import com.dating.mingle.requests.RegisterRequest;
import com.dating.mingle.responses.AuthResponse;
import com.dating.mingle.security.JwtProvider;
import com.dating.mingle.services.AuthService;
import com.dating.mingle.services.EmailService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.retry.support.RetryTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Set;
import java.util.UUID;

@Service
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtProvider jwtProvider;
    private final EmailService emailService;
    private final VerificationTokenRepository tokenRepository;
    private final RetryTemplate retryTemplate;

    public AuthServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtProvider jwtProvider, EmailService emailService, VerificationTokenRepository tokenRepository, RetryTemplate retryTemplate) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtProvider = jwtProvider;
        this.emailService = emailService;
        this.tokenRepository = tokenRepository;
        this.retryTemplate = retryTemplate;
    }

    @Override
    @Transactional
    public AuthResponse login(LoginRequest req) {

        User user = userRepository.findByEmail(req.getEmail()).orElseThrow(() -> new BadCredentialsException("Invalid credentials"));
        if (!passwordEncoder.matches(req.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Invalid credentials");
        }

        if (!user.isEnabled()) {
            throw new BadCredentialsException("Email not verified");
        }

        String token = jwtProvider.generateToken(user.getEmail());
        return AuthResponse.builder()
                .accessToken(token)
                .build();
    }

    @Override
    @Transactional
    public void register(RegisterRequest req) {
        if (userRepository.existsByEmail(req.getEmail())) {
            throw new IllegalArgumentException("Email already in use");
        }

        User user = User.builder()
                .email(req.getEmail())
                .password(passwordEncoder.encode(req.getPassword()))
                .firstName(req.getFirstName())
                .lastName(req.getLastName())
                .roles(Set.of(Role.ROLE_USER))
                .enabled(false)
                .build();
        var userSaved = userRepository.save(user);

        // create verification token
        VerificationToken vt = VerificationToken.builder()
                .token(UUID.randomUUID().toString())
                .user(userSaved)
                .expiryDate(Instant.now().plus(1, ChronoUnit.DAYS))
                .build();
        tokenRepository.save(vt);

        // send email via Kafka using a retry template
        retryTemplate.execute(context -> {
            emailService.sendVerificationEmail(userSaved.getEmail(), vt.getToken());
            return null;
        });
    }

    @Override
    @Transactional
    public void confirmEmail(String token) {

        VerificationToken vt = tokenRepository.findByToken(token).orElseThrow(() -> new IllegalArgumentException("Invalid token"));
        if (vt.getExpiryDate().isBefore(Instant.now())) {
            throw new IllegalArgumentException("Token expired");
        }

        User user = vt.getUser();
        user.setEnabled(true);
        userRepository.save(user);
        tokenRepository.delete(vt);
    }
}

