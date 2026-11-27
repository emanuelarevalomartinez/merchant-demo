package com.merchant.core.modules.organizations.service;

import com.merchant.core.modules.organizations.dto.CreateOrganizationRequest;
import com.merchant.core.modules.organizations.dto.CreateOrganizationResponse;
import com.merchant.core.modules.organizations.dto.OrganizationPageItem;
import com.merchant.core.modules.organizations.dto.OrganizationResponse;
import com.merchant.core.modules.organizations.dto.KycResponse;
import com.merchant.core.shared.response.PageResponse;

import java.util.List;
import java.util.UUID;

public interface OrganizationService {

    CreateOrganizationResponse createOrganization(CreateOrganizationRequest request,
                                                  List<String> fileNames,
                                                  UUID createdBy);

    OrganizationResponse getOrganizationById(UUID id);

    OrganizationResponse updateOrganization(UUID id, CreateOrganizationRequest request);

    void deleteOrganization(UUID id);

    PageResponse<OrganizationPageItem> listMyOrganizations(String status, int page, int size,
                                                           String sortBy, String sortDirection,
                                                           UUID createdBy);

    KycResponse getKycByOrganizationId(UUID organizationId);
}
