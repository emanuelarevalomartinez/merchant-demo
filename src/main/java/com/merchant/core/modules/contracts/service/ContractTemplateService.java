package com.merchant.core.modules.contracts.service;

import com.merchant.core.modules.contracts.dto.ContractTemplateRequest;
import com.merchant.core.modules.contracts.dto.ContractTemplateResponse;
import com.merchant.core.modules.contracts.entity.ContractTemplateEntity;
import com.merchant.core.modules.contracts.repository.ContractTemplateRepository;
import com.merchant.core.shared.exceptions.ApplicationException;
import com.merchant.core.shared.exceptions.ErrorMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ContractTemplateService {

    private final ContractTemplateRepository contractTemplateRepository;

    @Transactional
    public ContractTemplateResponse create(ContractTemplateRequest request) {
        if (contractTemplateRepository.findByCode(request.code()).isPresent()) {
            throw new ApplicationException(ErrorMessage.CONTRACT_TEMPLATE_NOT_FOUND,
                    "Template code already exists: " + request.code());
        }
        ContractTemplateEntity entity = ContractTemplateEntity.builder()
                .code(request.code())
                .name(request.name())
                .description(request.description())
                .content(request.content())
                .active(request.active() != null ? request.active() : true)
                .version(request.version() != null ? request.version() : "1.0")
                .build();
        entity = contractTemplateRepository.save(entity);
        return toResponse(entity);
    }

    @Transactional(readOnly = true)
    public ContractTemplateResponse getById(UUID id) {
        ContractTemplateEntity entity = contractTemplateRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.CONTRACT_TEMPLATE_NOT_FOUND,
                        "Contract template not found: " + id));
        return toResponse(entity);
    }

    @Transactional(readOnly = true)
    public ContractTemplateResponse getByCode(String code) {
        return contractTemplateRepository.findByCode(code)
                .map(this::toResponse)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.CONTRACT_TEMPLATE_NOT_FOUND,
                        "Contract template not found: " + code));
    }

    @Transactional(readOnly = true)
    public List<ContractTemplateResponse> listAll() {
        return contractTemplateRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void delete(UUID id) {
        if (!contractTemplateRepository.existsById(id)) {
            throw new ApplicationException(ErrorMessage.CONTRACT_TEMPLATE_NOT_FOUND,
                    "Contract template not found: " + id);
        }
        contractTemplateRepository.deleteById(id);
    }

    private ContractTemplateResponse toResponse(ContractTemplateEntity entity) {
        return new ContractTemplateResponse(
                entity.getId(),
                entity.getCode(),
                entity.getName(),
                entity.getDescription(),
                entity.getContent(),
                entity.getActive(),
                entity.getVersion(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
