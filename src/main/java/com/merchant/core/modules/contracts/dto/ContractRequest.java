package com.merchant.core.modules.contracts.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.UUID;

 
public record ContractRequest(

        @NotNull(message = "Organization ID is required")
        UUID organizationId,

        UUID templateId,

        @NotBlank(message = "Contract title is required")
        @Size(max = 255, message = "Title must not exceed 255 characters")
        String title,

        @Size(max = 4000, message = "Content must not exceed 4000 characters")
        String content,

        @Size(max = 30, message = "Status must not exceed 30 characters")
        String status

) {}
