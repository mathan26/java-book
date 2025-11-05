package com.example.usermicroservice.controller;

import com.example.usermicroservice.dto.ApiResponse;
import com.example.usermicroservice.dto.AuthRequest;
import com.example.usermicroservice.dto.AuthResponse;
import com.example.usermicroservice.dto.UserResponse;
import com.example.usermicroservice.mapper.UserMapper;
import com.example.usermicroservice.security.JwtTokenProvider;
import com.example.usermicroservice.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
@Tag(name = "Authentication", description = "Authentication management APIs")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtTokenProvider tokenProvider;
    private final UserService userService;
    private final UserMapper userMapper;

    @PostMapping("/login")
    @Operation(summary = "User login", description = "Authenticate user and return JWT token")
    public ResponseEntity<ApiResponse<AuthResponse>> login(@Valid @RequestBody AuthRequest authRequest) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            authRequest.getUsername(),
                            authRequest.getPassword()
                    )
            );

            String token = tokenProvider.generateToken(authRequest.getUsername());
            UserResponse userResponse = userMapper.toResponse(userService.findByUsername(authRequest.getUsername()));

            AuthResponse authResponse = AuthResponse.builder()
                    .token(token)
                    .user(userResponse)
                    .build();

            return ResponseEntity.ok(ApiResponse.success("Login successful", authResponse));
        } catch (BadCredentialsException e) {
            throw new BadCredentialsException("Invalid username or password");
        }
    }
}

