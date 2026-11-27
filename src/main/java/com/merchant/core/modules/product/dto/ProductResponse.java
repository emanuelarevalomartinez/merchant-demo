package com.merchant.core.modules.product.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

 
public record ProductResponse(

        UUID id,

        UUID categoryId,

        String sku,

        String name,

        String description,

        BigDecimal price,

        Integer stockQuantity,

        String unitOfMeasure,

        Boolean active,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {}
