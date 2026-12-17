package com.freshcart.auth;

import java.util.Locale;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.freshcart.auth.dtos.AuthResponse;
import com.freshcart.auth.dtos.AuthUser;
import com.freshcart.auth.dtos.LoginRequest;
import com.freshcart.auth.dtos.RegisterRequest;
import com.freshcart.exception.BadRequestException;
import com.freshcart.exception.DuplicateResourceException;
import com.freshcart.security.JwtService;
import com.freshcart.user.Role;
import com.freshcart.user.User;
import com.freshcart.user.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public AuthResponse signup(RegisterRequest request) {
        if (!request.password().equals(request.rePassword())) {
            throw new BadRequestException("Passwords do not match");
        }
        String normalizedEmail = request.email().trim().toLowerCase(Locale.ROOT);
        if (userRepository.existsByEmailIgnoreCase(normalizedEmail)) {
            throw new DuplicateResourceException("Email already exists");
        }

        User user = User.builder().name(request.name().trim()).email(normalizedEmail)
                .password(passwordEncoder.encode(request.password())).phone(request.phone().trim())
                .role(Role.USER).build();

        User saved = userRepository.saveAndFlush(user);
        return new AuthResponse("User Created successfully", AuthUser.of(saved), jwtService.generateToken(saved));

    }

    @Transactional
    public AuthResponse signin(LoginRequest request) {
        String email = request.email().trim().toLowerCase(Locale.ROOT);
        Authentication auth = authenticationManager
                .authenticate(new UsernamePasswordAuthenticationToken(email, request.password()));
        User user = (User) auth.getPrincipal();
        return new AuthResponse("Login successful", AuthUser.of(user), jwtService.generateToken(user));

    }

}
