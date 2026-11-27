package com.merchant.core.modules.product.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.util.UUID;

 
public record ProductRequest(

        @NotNull(message = "Category ID is required")
        UUID categoryId,

        @NotBlank(message = "SKU is required")
        @Size(min = 1, max = 100, message = "SKU must be between 1 and 100 characters")
        String sku,

        @NotBlank(message = "Product name is required")
        @Size(max = 255, message = "Product name must not exceed 255 characters")
        String name,

        @Size(max = 1000, message = "Description must not exceed 1000 characters")
        String description,

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.0", inclusive = false, message = "Price must be greater than zero")
        BigDecimal price,

        @PositiveOrZero(message = "Stock quantity must not be negative")
        Integer stockQuantity,

        @Size(max = 50, message = "Unit of measure must not exceed 50 characters")
        String unitOfMeasure

) {}
