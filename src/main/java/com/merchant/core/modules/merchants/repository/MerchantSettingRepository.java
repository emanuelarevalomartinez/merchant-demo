package com.merchant.core.modules.merchants.repository;

import com.merchant.core.modules.merchants.entity.MerchantSettingsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface MerchantSettingRepository extends JpaRepository<MerchantSettingsEntity, UUID> {

    Optional<MerchantSettingsEntity> findByOrganizationId(UUID organizationId);
}
