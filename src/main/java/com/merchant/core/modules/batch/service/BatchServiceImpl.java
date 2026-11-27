package com.merchant.core.modules.batch.service;

import com.merchant.core.modules.batch.dto.BatchRequest;
import com.merchant.core.modules.batch.dto.BatchResponse;
import com.merchant.core.modules.batch.entity.BatchEntity;
import com.merchant.core.modules.batch.repository.BatchRepository;
import com.merchant.core.modules.product.repository.ProductRepository;
import com.merchant.core.shared.exceptions.ApplicationException;
import com.merchant.core.shared.exceptions.ErrorMessage;
import com.merchant.core.shared.response.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BatchServiceImpl implements BatchService {

    private final BatchRepository batchRepository;
    private final ProductRepository productRepository;

    @Override
    @Transactional
    public BatchResponse create(BatchRequest request) {
        if (batchRepository.existsByBatchNumber(request.batchNumber())) {
            throw new ApplicationException(ErrorMessage.BATCH_NOT_FOUND,
                    "Batch number already exists: " + request.batchNumber());
        }
        if (!productRepository.existsById(request.productId())) {
            throw new ApplicationException(ErrorMessage.PRODUCT_NOT_FOUND,
                    "Product not found: " + request.productId());
        }
        LocalDate today = LocalDate.now();
        if (request.manufactureDate() != null && request.manufactureDate().isBefore(today)) {
            throw new ApplicationException(ErrorMessage.BATCH_NOT_FOUND,
                    "Manufacture date must be today or later");
        }
        if (request.expiryDate() != null && request.manufactureDate() != null
                && request.expiryDate().isBefore(request.manufactureDate())) {
            throw new ApplicationException(ErrorMessage.BATCH_NOT_FOUND,
                    "Expiry date must not be before manufacture date");
        }
        BatchEntity entity = BatchEntity.builder()
                .productId(request.productId())
                .batchNumber(request.batchNumber())
                .manufactureDate(request.manufactureDate())
                .expiryDate(request.expiryDate())
                .quantity(request.quantity())
                .status(request.status())
                .build();
        entity = batchRepository.save(entity);
        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public BatchResponse getById(UUID id) {
        BatchEntity entity = batchRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.BATCH_NOT_FOUND,
                        "Batch not found: " + id));
        return toResponse(entity);
    }

    @Override
    @Transactional
    public BatchResponse update(UUID id, BatchRequest request) {
        BatchEntity entity = batchRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.BATCH_NOT_FOUND,
                        "Batch not found: " + id));
        if (!productRepository.existsById(request.productId())) {
            throw new ApplicationException(ErrorMessage.PRODUCT_NOT_FOUND,
                    "Product not found: " + request.productId());
        }
        LocalDate today = LocalDate.now();
        if (request.manufactureDate() != null && request.manufactureDate().isBefore(today)) {
            throw new ApplicationException(ErrorMessage.BATCH_NOT_FOUND,
                    "Manufacture date must be today or later");
        }
        if (request.expiryDate() != null && request.manufactureDate() != null
                && request.expiryDate().isBefore(request.manufactureDate())) {
            throw new ApplicationException(ErrorMessage.BATCH_NOT_FOUND,
                    "Expiry date must not be before manufacture date");
        }
        entity.setProductId(request.productId());
        entity.setBatchNumber(request.batchNumber());
        entity.setManufactureDate(request.manufactureDate());
        entity.setExpiryDate(request.expiryDate());
        entity.setQuantity(request.quantity());
        entity.setStatus(request.status());
        entity = batchRepository.save(entity);
        return toResponse(entity);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!batchRepository.existsById(id)) {
            throw new ApplicationException(ErrorMessage.BATCH_NOT_FOUND,
                    "Batch not found: " + id);
        }
        batchRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<BatchResponse> listAll() {
        return batchRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<BatchResponse> listPaged(int page, int size) {
        Page<BatchEntity> result = batchRepository.findAll(
                PageRequest.of(page, size, Sort.by("batchNumber").ascending()));
        List<BatchResponse> content = result.getContent().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
        return new PageResponse<>(content, result.getNumber(), result.getSize(),
                result.getTotalElements(), result.getTotalPages());
    }

    private BatchResponse toResponse(BatchEntity entity) {
        return new BatchResponse(
                entity.getId(),
                entity.getProductId(),
                entity.getBatchNumber(),
                entity.getManufactureDate(),
                entity.getExpiryDate(),
                entity.getQuantity(),
                entity.getStatus(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
