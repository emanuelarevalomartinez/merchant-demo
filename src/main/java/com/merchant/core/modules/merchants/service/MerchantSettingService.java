package com.merchant.core.modules.merchants.service;

import com.merchant.core.modules.merchants.dto.CreateMerchantSettingRequest;
import com.merchant.core.modules.merchants.dto.MerchantSettingResponse;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface MerchantSettingService {

    MerchantSettingResponse createOrganization(CreateMerchantSettingRequest request);

    List<MerchantSettingResponse> getMerchants();

    MerchantSettingResponse getCurrentMerchant(UUID organizationId);

    Optional<MerchantSettingResponse> getByOrganizationId(UUID organizationId);

    MerchantSettingResponse updateOrganization(UUID organizationId, CreateMerchantSettingRequest request);

    void deleteOrganization(UUID organizationId);
}
