package com.merchant.core.modules.holidays.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.UUID;

 
public record HolidayRequest(

        @NotNull(message = "Holiday date is required")
        LocalDate holidayDate,

        @NotBlank(message = "Holiday name is required")
        @Size(max = 255, message = "Holiday name must not exceed 255 characters")
        String name,

        @Size(max = 500, message = "Description must not exceed 500 characters")
        String description,

        @Size(max = 10, message = "Country code must not exceed 10 characters")
        String countryCode,

        @Size(max = 50, message = "Type must not exceed 50 characters")
        String type

) {}
