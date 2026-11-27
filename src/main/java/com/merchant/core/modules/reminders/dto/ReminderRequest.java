package com.merchant.core.modules.reminders.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;
import java.util.UUID;

 
public record ReminderRequest(

        @NotBlank(message = "Reminder title is required")
        @Size(max = 255, message = "Title must not exceed 255 characters")
        String title,

        @Size(max = 1000, message = "Description must not exceed 1000 characters")
        String description,

        @NotNull(message = "Remind at is required")
        LocalDateTime remindAt,

        @Size(max = 50, message = "Channel must not exceed 50 characters")
        String channel,

        UUID userId

) {}
