package com.merchant.core.modules.reminders.service;

import com.merchant.core.modules.reminders.dto.ReminderRequest;
import com.merchant.core.modules.reminders.dto.ReminderResponse;
import com.merchant.core.modules.reminders.entity.ReminderEntity;
import com.merchant.core.modules.reminders.repository.ReminderRepository;
import com.merchant.core.modules.users.repository.UserRepository;
import com.merchant.core.shared.exceptions.ApplicationException;
import com.merchant.core.shared.exceptions.ErrorMessage;
import com.merchant.core.shared.response.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReminderServiceImpl implements ReminderService {

    private final ReminderRepository reminderRepository;
    private final UserRepository userRepository;

    @Override
    @Transactional
    public ReminderResponse create(ReminderRequest request) {
        if (request.userId() != null && !userRepository.existsById(request.userId())) {
            throw new ApplicationException(ErrorMessage.USER_NOT_FOUND_ID,
                    "User not found: " + request.userId());
        }
        ReminderEntity entity = ReminderEntity.builder()
                .title(request.title())
                .description(request.description())
                .remindAt(request.remindAt())
                .channel(request.channel())
                .userId(request.userId())
                .build();
        entity = reminderRepository.save(entity);
        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public ReminderResponse getById(UUID id) {
        ReminderEntity entity = reminderRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.REMINDER_NOT_FOUND,
                        "Reminder not found: " + id));
        return toResponse(entity);
    }

    @Override
    @Transactional
    public ReminderResponse update(UUID id, ReminderRequest request) {
        ReminderEntity entity = reminderRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.REMINDER_NOT_FOUND,
                        "Reminder not found: " + id));
        if (request.userId() != null && !userRepository.existsById(request.userId())) {
            throw new ApplicationException(ErrorMessage.USER_NOT_FOUND_ID,
                    "User not found: " + request.userId());
        }
        entity.setTitle(request.title());
        entity.setDescription(request.description());
        entity.setRemindAt(request.remindAt());
        entity.setChannel(request.channel());
        entity.setUserId(request.userId());
        entity = reminderRepository.save(entity);
        return toResponse(entity);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!reminderRepository.existsById(id)) {
            throw new ApplicationException(ErrorMessage.REMINDER_NOT_FOUND,
                    "Reminder not found: " + id);
        }
        reminderRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReminderResponse> listByUser(UUID userId) {
        return reminderRepository.findByUserId(userId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ReminderResponse> listPaged(int page, int size) {
        Page<ReminderEntity> result = reminderRepository.findAll(
                PageRequest.of(page, size, Sort.by("remindAt").ascending()));
        List<ReminderResponse> content = result.getContent().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
        return new PageResponse<>(content, result.getNumber(), result.getSize(),
                result.getTotalElements(), result.getTotalPages());
    }

    private ReminderResponse toResponse(ReminderEntity entity) {
        return new ReminderResponse(
                entity.getId(),
                entity.getTitle(),
                entity.getDescription(),
                entity.getRemindAt(),
                entity.getChannel(),
                entity.getStatus(),
                entity.getUserId(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
