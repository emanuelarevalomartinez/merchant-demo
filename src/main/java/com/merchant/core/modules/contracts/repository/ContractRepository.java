package com.merchant.core.modules.contracts.repository;

import com.merchant.core.modules.contracts.entity.ContractEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ContractRepository extends JpaRepository<ContractEntity, UUID> {

    Optional<ContractEntity> findByContractNumber(String contractNumber);

    List<ContractEntity> findByOrganizationId(UUID organizationId);
}
