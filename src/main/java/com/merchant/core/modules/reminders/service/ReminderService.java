package com.merchant.core.modules.reminders.service;

import com.merchant.core.modules.reminders.dto.ReminderRequest;
import com.merchant.core.modules.reminders.dto.ReminderResponse;
import com.merchant.core.shared.response.PageResponse;

import java.util.List;
import java.util.UUID;

public interface ReminderService {
    ReminderResponse create(ReminderRequest request);
    ReminderResponse getById(UUID id);
    ReminderResponse update(UUID id, ReminderRequest request);
    void delete(UUID id);
    List<ReminderResponse> listByUser(UUID userId);
    PageResponse<ReminderResponse> listPaged(int page, int size);
}
