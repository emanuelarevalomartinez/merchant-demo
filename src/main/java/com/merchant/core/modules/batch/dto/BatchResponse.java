package com.merchant.core.modules.batch.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record BatchResponse(

        UUID id,

        UUID productId,

        String batchNumber,

        LocalDate manufactureDate,

        LocalDate expiryDate,

        Integer quantity,

        String status,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {}
