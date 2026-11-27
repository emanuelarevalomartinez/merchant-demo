package com.merchant.core.modules.merchants.dto;

import com.fasterxml.jackson.databind.JsonNode;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.util.List;
import java.util.UUID;

public record CreateMerchantSettingRequest(

        @Schema(description = "Identifier of the organization these settings belong to",
                example = "550e8400-e29b-41d4-a716-446655440000", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "Organization ID is required")
        UUID organizationId,

        @Schema(description = "Short business description shown to end customers", example = "Retail banking")
        @Size(max = 2000, message = "Business description must not exceed 2000 characters")
        String businessDescription,

        @Schema(description = "Public website URL", example = "https://www.bandec.cu")
        @NotBlank(message = "Website URL is required")
        @Pattern(regexp = "^https?://.+$", message = "Website URL must be a valid URL")
        String webpage,

        @Schema(description = "Support email for customer inquiries", example = "support@bandec.cu", maxLength = 255)
        @Email(message = "Support email must be valid")
        @Size(max = 255, message = "Support email must not exceed 255 characters")
        String supportEmail,

        @Schema(description = "Support phone for customer inquiries", example = "+53 7 555 9999", maxLength = 20)
        @Size(max = 20, message = "Support phone must not exceed 20 characters")
        String supportPhone,

        @Schema(description = "ISO 4217 default currency code (3 letters)", example = "CAD", maxLength = 3)
        @Size(min = 3, max = 3, message = "Default currency must be a 3-letter ISO code")
        String defaultCurrency,

        @Schema(description = "List of ISO 4217 accepted currency codes (3 letters each)",
                example = "[\"CAD\", \"USD\", \"EUR\"]")
        List<@Size(min = 3, max = 3, message = "Each currency must be a 3-letter ISO code") String> acceptedCurrencies,

        @Schema(description = "Maximum amount allowed per single transaction, in minor units", example = "1000000")
        Long maxTransactionAmount,

        @Schema(description = "Daily transaction limit, in minor units", example = "5000000")
        Long dailyTransactionLimit,

        @Schema(description = "Monthly transaction limit, in minor units", example = "50000000")
        Long monthlyTransactionLimit,

        @Schema(description = "Settlement frequency (e.g. DAILY, WEEKLY, MONTHLY)",
                example = "DAILY", maxLength = 20)
        @Size(max = 20, message = "Settlement frequency must not exceed 20 characters")
        String settlementFrequency,

        @Schema(description = "Number of days of delay before settlement", example = "2")
        Integer settlementDelayDays,

        @Schema(description = "Whether 3D Secure is required for payments", example = "true")
        Boolean requires3ds,

        @Schema(description = "Whether recurring payments are allowed", example = "false")
        Boolean allowsRecurring,

        @Schema(description = "Whether refunds are allowed", example = "true")
        Boolean allowsRefunds,

        @Schema(description = "Maximum number of days after a payment in which a refund is allowed",
                example = "90")
        Integer maxRefundWindowDays,

        @Schema(description = "Notification settings as JSON",
                example = "{\"email\":{\"refund\":true}}")
        JsonNode notificationSettings

) {}
