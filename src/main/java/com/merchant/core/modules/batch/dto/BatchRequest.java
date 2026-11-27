package com.merchant.core.modules.batch.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

public record BatchRequest(

        @NotNull(message = "Product ID is required")
        UUID productId,

        @NotBlank(message = "Batch number is required")
        @Size(min = 3, max = 100, message = "Batch number must be between 3 and 100 characters")
        String batchNumber,

        LocalDate manufactureDate,

        LocalDate expiryDate,

        @NotNull(message = "Quantity is required")
        @PositiveOrZero(message = "Quantity must not be negative")
        Integer quantity,

        @Size(max = 20, message = "Status must not exceed 20 characters")
        String status

) {}
