package com.merchant.core.modules.subscription_plan.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.List;
import java.util.UUID;

 
public record SubscriptionPlanRequest(

        @NotBlank(message = "Plan name is required")
        @Size(max = 255, message = "Plan name must not exceed 255 characters")
        String name,

        @NotBlank(message = "Plan code is required")
        @Size(max = 100, message = "Plan code must not exceed 100 characters")
        String code,

        @Size(max = 1000, message = "Description must not exceed 1000 characters")
        String description,

        @NotNull(message = "Price is required")
        BigDecimal price,

        @NotBlank(message = "Currency is required")
        @Size(min = 3, max = 3, message = "Currency must be a 3-letter ISO code")
        String currency,

        @NotBlank(message = "Billing interval is required")
        @Size(max = 20, message = "Interval must not exceed 20 characters")
        String interval,

        Integer trialDays,

        List<@Size(max = 100, message = "Each feature must not exceed 100 characters") String> features

) {}
