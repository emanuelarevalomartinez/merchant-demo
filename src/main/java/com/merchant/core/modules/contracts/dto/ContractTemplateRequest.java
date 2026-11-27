package com.merchant.core.modules.contracts.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.util.UUID;

 
public record ContractTemplateRequest(

        @NotBlank(message = "Template code is required")
        @Size(max = 100, message = "Code must not exceed 100 characters")
        String code,

        @NotBlank(message = "Template name is required")
        @Size(max = 255, message = "Name must not exceed 255 characters")
        String name,

        @Size(max = 1000, message = "Description must not exceed 1000 characters")
        String description,

        String content,

        Boolean active,

        @Size(max = 20, message = "Version must not exceed 20 characters")
        String version

) {}
