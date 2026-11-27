package com.merchant.core.modules.auth.dto;

public record RefreshTokenResponseDTO(
        String accessToken,
        String refreshToken
) {
}
