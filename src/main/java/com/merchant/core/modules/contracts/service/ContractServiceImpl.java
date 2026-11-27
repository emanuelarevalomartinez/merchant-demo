package com.merchant.core.modules.contracts.service;

import com.merchant.core.modules.contracts.dto.ContractRequest;
import com.merchant.core.modules.contracts.dto.ContractResponse;
import com.merchant.core.modules.contracts.entity.ContractEntity;
import com.merchant.core.modules.contracts.repository.ContractRepository;
import com.merchant.core.modules.contracts.repository.ContractTemplateRepository;
import com.merchant.core.shared.exceptions.ApplicationException;
import com.merchant.core.shared.exceptions.ErrorMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class ContractServiceImpl implements ContractService {

    private final ContractRepository contractRepository;
    private final ContractTemplateRepository contractTemplateRepository;

    @Override
    @Transactional
    public ContractResponse create(ContractRequest request) {
        if (request.templateId() != null) {
            contractTemplateRepository.findById(request.templateId())
                    .orElseThrow(() -> new ApplicationException(ErrorMessage.CONTRACT_TEMPLATE_NOT_FOUND,
                            "Contract template not found: " + request.templateId()));
        }
        ContractEntity entity = ContractEntity.builder()
                .contractNumber("CONT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .organizationId(request.organizationId())
                .templateId(request.templateId())
                .title(request.title())
                .content(request.content())
                .status(request.status() != null ? request.status() : "DRAFT")
                .build();
        entity = contractRepository.save(entity);
        log.info("Created contract id={} number={}", entity.getId(), entity.getContractNumber());
        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public ContractResponse getById(UUID id) {
        ContractEntity entity = contractRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.CONTRACT_NOT_FOUND,
                        "Contract not found: " + id));
        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ContractResponse> listByOrganization(UUID organizationId) {
        return contractRepository.findByOrganizationId(organizationId).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

     
    @Transactional
    public ContractResponse generateMock(UUID organizationId, UUID templateId, String title) {
        if (templateId != null) {
            contractTemplateRepository.findById(templateId)
                    .orElseThrow(() -> new ApplicationException(ErrorMessage.CONTRACT_TEMPLATE_NOT_FOUND,
                            "Contract template not found: " + templateId));
        }
        log.info("Mock contract generation for organization={} template={}", organizationId, templateId);
        ContractEntity entity = ContractEntity.builder()
                .contractNumber("CONT-MOCK-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase())
                .organizationId(organizationId)
                .templateId(templateId)
                .title(title)
                .content("Mock contract content for template " + templateId)
                .status("GENERATED")
                .pdfUrl("/mock/contracts/" + UUID.randomUUID() + ".pdf")
                .signedAt(LocalDateTime.now())
                .build();
        entity = contractRepository.save(entity);
        return toResponse(entity);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!contractRepository.existsById(id)) {
            throw new ApplicationException(ErrorMessage.CONTRACT_NOT_FOUND,
                    "Contract not found: " + id);
        }
        contractRepository.deleteById(id);
    }

    private ContractResponse toResponse(ContractEntity entity) {
        return new ContractResponse(
                entity.getId(),
                entity.getContractNumber(),
                entity.getOrganizationId(),
                entity.getTemplateId(),
                entity.getTitle(),
                entity.getContent(),
                entity.getStatus(),
                entity.getSignedAt(),
                entity.getSignedBy(),
                entity.getPdfUrl(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
