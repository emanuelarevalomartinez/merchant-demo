package com.merchant.core.modules.auth.service;

import com.merchant.core.modules.auth.providers.CustomUserDetails;
import com.merchant.core.modules.users.enums.UserRole;
import com.merchant.core.shared.exceptions.ApplicationException;
import com.merchant.core.shared.exceptions.ErrorMessage;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.UUID;

public final class SecurityUtils {

    private SecurityUtils() {
    }

    public static Authentication getAuthentication() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        if (auth == null) {
            throw new ApplicationException(ErrorMessage.UNAUTHORIZED, "");
        }
        return auth;
    }

    public static CustomUserDetails getCurrentUserDetails() {
        Authentication auth = getAuthentication();
        if (!(auth.getPrincipal() instanceof CustomUserDetails user)) {
            throw new ApplicationException(ErrorMessage.UNAUTHORIZED, "");
        }
        return user;
    }

    public static UUID getCurrentUserId() {
        return getCurrentUserDetails().getId();
    }

    public static String getCurrentUsername() {
        return getCurrentUserDetails().getUsername();
    }

    public static UserRole getCurrentRole() {
        String authority = getCurrentUserDetails()
                .getAuthorities()
                .stream()
                .findFirst()
                .orElseThrow(() -> new ApplicationException(
                        ErrorMessage.UNAUTHORIZED,
                        "Authenticated user has no role"
                ))
                .getAuthority();

        return UserRole.valueOf(authority.replace("ROLE_", ""));
    }

    public static boolean hasRole(UserRole role) {
        return getCurrentRole() == role;
    }

    public static boolean isAdmin() {
        return hasRole(UserRole.ADMIN);
    }
}
