package com.merchant.core.modules.contracts.service;

import com.merchant.core.modules.contracts.dto.ContractRequest;
import com.merchant.core.modules.contracts.dto.ContractResponse;
import com.merchant.core.shared.response.PageResponse;

import java.util.List;
import java.util.UUID;

public interface ContractService {
    ContractResponse create(ContractRequest request);
    ContractResponse getById(UUID id);
    List<ContractResponse> listByOrganization(UUID organizationId);
    ContractResponse generateMock(UUID organizationId, UUID templateId, String title);
    void delete(UUID id);
}
