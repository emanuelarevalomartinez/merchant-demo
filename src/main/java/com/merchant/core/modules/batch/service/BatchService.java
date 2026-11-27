package com.merchant.core.modules.batch.service;

import com.merchant.core.modules.batch.dto.BatchRequest;
import com.merchant.core.modules.batch.dto.BatchResponse;
import com.merchant.core.shared.response.PageResponse;

import java.util.List;
import java.util.UUID;

public interface BatchService {
    BatchResponse create(BatchRequest request);
    BatchResponse getById(UUID id);
    BatchResponse update(UUID id, BatchRequest request);
    void delete(UUID id);
    List<BatchResponse> listAll();
    PageResponse<BatchResponse> listPaged(int page, int size);
}
