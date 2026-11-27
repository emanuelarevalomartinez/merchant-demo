package com.merchant.core.modules.auth.dto;

import com.merchant.core.modules.users.entity.UserEntity;
import com.merchant.core.modules.users.enums.UserRole;

import java.time.LocalDateTime;
import java.util.UUID;

public record LoginResponseDTO(
        UUID id,
        String username,
        String email,
        UserRole role,
        Boolean active,
        LocalDateTime createdAt,
        LocalDateTime updatedAt,
        LocalDateTime lastLogin,
        String accessToken,
        String refreshToken
) {

    public static LoginResponseDTO fromEntity(UserEntity user, String accessToken, String refreshToken) {

        return new LoginResponseDTO(
                user.getId(),
                user.getUsername(),
                user.getEmail(),
                user.getRole(),
                user.getActive(),
                user.getCreatedAt(),
                user.getUpdatedAt(),
                user.getLastLogin(),
                accessToken,
                refreshToken
        );
    }

}
