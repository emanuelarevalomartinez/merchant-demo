package com.merchant.core.modules.auth.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RefreshTokenDTO(

        @NotBlank(message = "The refresh token is required")
        @Size(max = 512, message = "The refresh token must not exceed 512 characters")
        String refreshToken
) {
}
