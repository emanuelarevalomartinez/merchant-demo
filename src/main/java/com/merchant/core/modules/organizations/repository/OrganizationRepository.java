package com.merchant.core.modules.organizations.repository;

import com.merchant.core.modules.organizations.entity.OrganizationEntity;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface OrganizationRepository extends JpaRepository<OrganizationEntity, UUID>, JpaSpecificationExecutor<OrganizationEntity> {

    Optional<OrganizationEntity> findByExternalId(String externalId);

    Optional<OrganizationEntity> findByTaxId(String taxId);

    Optional<OrganizationEntity> findByKycId(String kycId);

    List<OrganizationEntity> findAllByCreatedBy(UUID createdBy);

    List<OrganizationEntity> findAllByCreatedByAndStatus(UUID createdBy, String status);

    boolean existsByTaxId(String taxId);

    Page<OrganizationEntity> findAllByCreatedBy(UUID createdBy, Pageable pageable);

    Page<OrganizationEntity> findAllByCreatedByAndStatus(UUID createdBy, String status, Pageable pageable);
}
