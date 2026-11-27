package com.merchant.core.modules.batch.repository;

import com.merchant.core.modules.batch.entity.BatchEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface BatchRepository extends JpaRepository<BatchEntity, UUID> {

    Optional<BatchEntity> findByBatchNumber(String batchNumber);

    boolean existsByBatchNumber(String batchNumber);
}
