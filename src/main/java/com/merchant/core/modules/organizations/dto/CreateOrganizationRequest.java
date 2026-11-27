package com.merchant.core.modules.organizations.dto;

import com.merchant.core.shared.validation.ValidCountryCode;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.UUID;

public record CreateOrganizationRequest(

        @NotBlank(message = "Legal name is required")
        @Size(max = 255, message = "Legal name must not exceed 255 characters")
        String legalName,

        @Size(max = 255, message = "Trade name must not exceed 255 characters")
        String tradeName,

        @NotBlank(message = "Tax ID is required")
        @Size(max = 50, message = "Tax ID must not exceed 50 characters")
        String taxId,

        @NotBlank(message = "Country code is required")
        @Size(max = 10, message = "Country code must not exceed 10 characters")
        @ValidCountryCode(message = "Invalid ISO country code")
        String countryCode,

        @NotBlank(message = "Organization type is required")
        @Size(max = 255, message = "Organization type must not exceed 255 characters")
        String organizationType,

        @Size(max = 255, message = "Organization type ID must not exceed 255 characters")
        String organizationTypeId,

        @Size(max = 10, message = "Industry code must not exceed 10 characters")
        String industryCode,

        @NotBlank(message = "Address is required")
        @Size(max = 255, message = "Address must not exceed 255 characters")
        String address,

        @Size(max = 255, message = "Phone must not exceed 255 characters")
        String phone,

        @Pattern(regexp = "^$|^https?://.+$", message = "Web page must be a valid URL")
        @Size(max = 255, message = "Web page must not exceed 255 characters")
        String webPage,

        @Size(max = 255, message = "Email must not exceed 255 characters")
        @Email(message = "Email must be valid")
        String email,

        @NotNull(message = "Subscription plan is required")
        UUID subscriptionPlanId,

        @NotNull(message = "Document codes are required")
        @Size(min = 1, message = "At least one document code is required")
        List<@NotBlank(message = "Document code must not be blank")
              @Size(max = 100, message = "Document code must not exceed 100 characters") String> documentCodes,

        @Size(max = 20, message = "Up to 20 file paths are allowed")
        List<@Size(max = 255, message = "File path must not exceed 255 characters") String> filePaths

) {}
