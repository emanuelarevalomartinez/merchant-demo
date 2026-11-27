package com.merchant.core.modules.auth.service;

import com.merchant.core.modules.auth.dto.*;
import com.merchant.core.modules.auth.providers.CustomUserDetails;
import com.merchant.core.modules.users.enums.UserRole;
import org.springframework.security.core.Authentication;

import java.util.UUID;

public interface AuthService {
    void register(RegisterUserDTO dto);
    LoginResponseDTO login(LoginUserDTO dto);
    RefreshTokenResponseDTO refresh(String refreshToken);
    Authentication getAuthentication();
    CustomUserDetails getCurrentUserDetails();
    UUID getCurrentUserId();
    UserRole getCurrentRole();
}
