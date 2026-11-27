package com.merchant.core.modules.subscription_plan.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

 
public record SubscriptionPlanResponse(

        UUID id,

        String name,

        String code,

        String description,

        BigDecimal price,

        String currency,

        String interval,

        Integer trialDays,

        List<String> features,

        Boolean active,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {}
