package com.merchant.core.modules.merchants.dto;

import com.fasterxml.jackson.databind.JsonNode;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

 
public record MerchantSettingResponse(

         
        UUID organizationId,

         
        String legalName,

         
        String status,

         
        String businessDescription,

         
        String websiteUrl,

         
        String supportEmail,

         
        String supportPhone,

         
        String defaultCurrency,

         
        List<String> acceptedCurrencies,

         
        Long maxTransactionAmount,

         
        Long dailyTransactionLimit,

         
        Long monthlyTransactionLimit,

         
        String settlementFrequency,

         
        Integer settlementDelayDays,

         
        Boolean requires3ds,

         
        Boolean allowsRecurring,

         
        Boolean allowsRefunds,

         
        Integer maxRefundWindowDays,

         
        JsonNode notificationSettings,

         
        OffsetDateTime createdAt,

         
        OffsetDateTime updatedAt

) {}
