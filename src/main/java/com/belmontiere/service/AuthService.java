package com.belmontiere.service;

import com.belmontiere.dto.request.LoginRequest;
import com.belmontiere.dto.request.RegisterRequest;
import com.belmontiere.entity.User;
import com.belmontiere.entity.enums.UserRole;
import com.belmontiere.exception.DuplicateResourceException;
import com.belmontiere.repository.UserRepository;
import com.belmontiere.security.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    @Transactional
    public TokenPair register(RegisterRequest request) {
        if (userRepository.findByEmail(request.email()).isPresent()) {
            throw new DuplicateResourceException("Email is already registered.");
        }
        if (userRepository.findByUsername(request.username()).isPresent()) { 
            throw new DuplicateResourceException("Username is already taken.");
        }

        User user = User.builder()
                .username(request.username())
                .email(request.email())
                .passwordHash(passwordEncoder.encode(request.password()))
                .role(UserRole.USER)
                .build();

        userRepository.save(user);
        return generateTokens(user);
    }

    public TokenPair authenticate(LoginRequest request) {
        
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.email(), request.password())
        );

        User user = userRepository.findByEmail(request.email())
                .orElseThrow(); 
        
        return generateTokens(user);
    }

    private TokenPair generateTokens(User user) {
        String accessToken = jwtService.generateAccessToken(user);
        String refreshToken = jwtService.generateRefreshToken(user);
        return new TokenPair(accessToken, refreshToken);
    }

    
    public record TokenPair(String accessToken, String refreshToken) {}
}