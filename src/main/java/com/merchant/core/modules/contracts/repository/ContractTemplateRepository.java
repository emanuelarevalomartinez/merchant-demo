package com.merchant.core.modules.contracts.repository;

import com.merchant.core.modules.contracts.entity.ContractTemplateEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface ContractTemplateRepository extends JpaRepository<ContractTemplateEntity, UUID> {

    Optional<ContractTemplateEntity> findByCode(String code);

    List<ContractTemplateEntity> findByActive(Boolean active);
}
