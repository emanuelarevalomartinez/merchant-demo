package com.merchant.core.modules.reminders.repository;

import com.merchant.core.modules.reminders.entity.ReminderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

public interface ReminderRepository extends JpaRepository<ReminderEntity, UUID> {

    List<ReminderEntity> findByUserId(UUID userId);

    List<ReminderEntity> findByStatus(String status);
}
