package com.merchant.core.modules.reminders.dto;

import java.time.LocalDateTime;
import java.util.UUID;

 
public record ReminderResponse(

        UUID id,

        String title,

        String description,

        LocalDateTime remindAt,

        String channel,

        String status,

        UUID userId,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {}
