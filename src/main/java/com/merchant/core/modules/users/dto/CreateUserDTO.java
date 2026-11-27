package com.merchant.core.modules.users.dto;

import com.merchant.core.modules.users.enums.UserRole;
import jakarta.validation.constraints.*;

public record CreateUserDTO(

        @NotBlank(message = "The username is required")
        @Size(min = 3, max = 50, message = "The username must be between 3 and 50 characters")
        @Pattern(
                regexp = "^[a-zA-Z0-9_]+$",
                message = "The username may only contain letters, numbers and underscores"
        )
        String username,

        @NotBlank(message = "The password is required")
        @Size(min = 8, max = 100, message = "The password must be between 8 and 100 characters")
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
                message = "The password must contain at least one uppercase letter, one lowercase letter, one number and one special character"
        )
        String password,

        @NotBlank(message = "The email is required")
        @Email(message = "The email must be valid")
        @Size(max = 100, message = "The email must not exceed 100 characters")
        String email,

        @NotNull(message = "The role is required")
        UserRole role,

        @NotNull(message = "The active status is required")
        Boolean isActive

) {
}
