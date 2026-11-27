package com.merchant.core.modules.holidays.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

 
public record HolidayResponse(

        UUID id,

        LocalDate holidayDate,

        String name,

        String description,

        String countryCode,

        String type,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {}
