package com.merchant.core.modules.contracts.dto;

import java.time.LocalDateTime;
import java.util.UUID;

 
public record ContractTemplateResponse(

        UUID id,

        String code,

        String name,

        String description,

        String content,

        Boolean active,

        String version,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {}
