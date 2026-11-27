package com.merchant.core.modules.auth.controller;

import com.merchant.core.modules.auth.dto.*;
import com.merchant.core.modules.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@Valid @RequestBody RegisterUserDTO registerUserDTO) {

        authService.register(registerUserDTO);

        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponseDTO> login(@Valid @RequestBody LoginUserDTO loginUserDTO) {

        LoginResponseDTO user = authService.login(loginUserDTO);

        return ResponseEntity.ok(user);
    }

    @PostMapping("/refresh")
    public ResponseEntity<RefreshTokenResponseDTO> refresh(
            @Valid @RequestBody RefreshTokenDTO refreshTokenRequestDTO
    ) {
        RefreshTokenResponseDTO response = authService.refresh(refreshTokenRequestDTO.refreshToken());

        return ResponseEntity.ok(response);
    }
}