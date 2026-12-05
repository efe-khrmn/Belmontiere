package com.belmontiere.controller;

import com.belmontiere.dto.response.AuthResponse;
import com.belmontiere.dto.request.LoginRequest;
import com.belmontiere.dto.request.RegisterRequest;
import com.belmontiere.service.AuthService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(
            @Valid @RequestBody RegisterRequest request,
            HttpServletResponse response
    ) {
        AuthService.TokenPair tokens = authService.register(request);
        setRefreshTokenCookie(response, tokens.refreshToken());
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new AuthResponse(tokens.accessToken(), "User registered successfully"));
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @Valid @RequestBody LoginRequest request,
            HttpServletResponse response
    ) {
        AuthService.TokenPair tokens = authService.authenticate(request);
        setRefreshTokenCookie(response, tokens.refreshToken());
        
        return ResponseEntity.ok(new AuthResponse(tokens.accessToken(), "Login successful"));
    }

    
    private void setRefreshTokenCookie(HttpServletResponse response, String refreshToken) {
        ResponseCookie cookie = ResponseCookie.from("refresh_token", refreshToken)
                .httpOnly(true) 
                .secure(false)  
                .path("/api/auth/refresh") 
                .maxAge(7 * 24 * 60 * 60) 
                .sameSite("Strict") 
                .build();
                
        response.addHeader(HttpHeaders.SET_COOKIE, cookie.toString());
    }
}