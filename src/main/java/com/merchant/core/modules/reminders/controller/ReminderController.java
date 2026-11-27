package com.merchant.core.modules.reminders.controller;

import com.merchant.core.modules.reminders.dto.ReminderRequest;
import com.merchant.core.modules.reminders.dto.ReminderResponse;
import com.merchant.core.modules.reminders.service.ReminderService;
import com.merchant.core.shared.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/reminders")
@RequiredArgsConstructor
public class ReminderController {

    private final ReminderService reminderService;

    @PostMapping
    public ResponseEntity<ReminderResponse> create(@Valid @RequestBody ReminderRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(reminderService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<ReminderResponse>> listByUser(
            @RequestParam UUID userId) {
        return ResponseEntity.ok(reminderService.listByUser(userId));
    }

    @GetMapping("/paged")
    public ResponseEntity<PageResponse<ReminderResponse>> listPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(reminderService.listPaged(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReminderResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(reminderService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ReminderResponse> update(@PathVariable UUID id,
                                                   @Valid @RequestBody ReminderRequest request) {
        return ResponseEntity.ok(reminderService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        reminderService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
