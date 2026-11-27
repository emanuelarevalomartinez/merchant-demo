package com.merchant.core.modules.auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record LoginUserDTO(

        @NotBlank(message = "The email is required")
        @Email(message = "The email must be valid")
        @Size(max = 100, message = "The email must not exceed 100 characters")
        String email,

        @NotBlank(message = "The password is required")
        @Size(min = 8, max = 100, message = "The password must be between 8 and 100 characters")
        String password

) {
}
