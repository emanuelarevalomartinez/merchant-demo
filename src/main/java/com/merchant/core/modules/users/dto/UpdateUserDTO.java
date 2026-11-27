package com.merchant.core.modules.users.dto;

import com.merchant.core.modules.users.enums.UserRole;
import jakarta.validation.constraints.*;

public record UpdateUserDTO(

        @Size(min = 3, max = 50, message = "The username must be between 3 and 50 characters")
        @Pattern(
                regexp = "^[a-zA-Z0-9_]+$",
                message = "The username may only contain letters, numbers and underscores"
        )
        String username,

        @Size(min = 8, max = 100, message = "The password must be between 8 and 100 characters")
        @Pattern(
                regexp = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$",
                message = "The password must contain at least one uppercase letter, one lowercase letter, one number and one special character"
        )
        String password,

        @Email(message = "The email must be valid")
        @Size(max = 100, message = "The email must not exceed 100 characters")
        String email,

        UserRole role,

        Boolean isActive
) {

        public UpdateUserDTO withUsername(String username) {
                return new UpdateUserDTO(username, this.password, this.email, this.role, this.isActive);
        }

        public UpdateUserDTO withPassword(String password) {
                return new UpdateUserDTO(this.username, password, this.email, this.role, this.isActive);
        }

        public UpdateUserDTO withEmail(String email) {
                return new UpdateUserDTO(this.username, this.password, email, this.role, this.isActive);
        }

        public UpdateUserDTO withRole(UserRole role) {
                return new UpdateUserDTO(this.username, this.password, this.email, role, this.isActive);
        }

        public UpdateUserDTO withIsActive(Boolean isActive) {
                return new UpdateUserDTO(this.username, this.password, this.email, this.role, isActive);
        }

}
