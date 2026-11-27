package com.merchant.core.modules.organizations.repository;

import com.merchant.core.modules.organizations.entity.KycRecordEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface KycRecordRepository extends JpaRepository<KycRecordEntity, UUID> {

    Optional<KycRecordEntity> findByKycId(String kycId);

    Optional<KycRecordEntity> findByOrganizationId(UUID organizationId);
}
