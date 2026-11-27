package com.merchant.core.modules.auth.service;

import com.merchant.core.modules.auth.dto.RefreshTokenResponseDTO;
import com.merchant.core.modules.users.entity.UserEntity;

public interface RefreshTokenService {
    String createAndSaveRefreshToken(UserEntity user);
    RefreshTokenResponseDTO validateAndSaveNewRefreshToken(String refreshToken);
}
