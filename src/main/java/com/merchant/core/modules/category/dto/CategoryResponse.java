package com.merchant.core.modules.category.dto;

import java.time.LocalDateTime;
import java.util.UUID;

 
public record CategoryResponse(

        UUID id,

        String name,

        String code,

        String description,

        UUID parentId,

        Boolean active,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {}
