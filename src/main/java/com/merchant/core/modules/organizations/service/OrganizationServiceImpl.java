package com.merchant.core.modules.organizations.service;

import com.merchant.core.modules.organizations.dto.CreateOrganizationRequest;
import com.merchant.core.modules.organizations.dto.CreateOrganizationResponse;
import com.merchant.core.modules.organizations.dto.KycDocumentDto;
import com.merchant.core.modules.organizations.dto.OrganizationPageItem;
import com.merchant.core.modules.organizations.dto.OrganizationResponse;
import com.merchant.core.modules.organizations.dto.KycResponse;
import com.merchant.core.modules.organizations.entity.KycRecordEntity;
import com.merchant.core.modules.organizations.entity.OrganizationEntity;
import com.merchant.core.modules.organizations.mapper.OrganizationMapper;
import com.merchant.core.modules.organizations.repository.KycRecordRepository;
import com.merchant.core.modules.organizations.repository.OrganizationRepository;
import com.merchant.core.shared.exceptions.ApplicationException;
import com.merchant.core.shared.exceptions.ErrorMessage;
import com.merchant.core.shared.response.PageResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

@Slf4j
@Service
@RequiredArgsConstructor
public class OrganizationServiceImpl implements OrganizationService {

    private final OrganizationRepository organizationRepository;
    private final KycRecordRepository kycRecordRepository;

    @Override
    @Transactional
    public CreateOrganizationResponse createOrganization(CreateOrganizationRequest request,
                                                         List<String> fileNames,
                                                         UUID createdBy) {
        if (organizationRepository.existsByTaxId(request.taxId())) {
            throw new ApplicationException(ErrorMessage.ORGANIZATION_TAX_ID_CONFLICT,
                    "Organization with tax ID already exists: " + request.taxId());
        }

        OrganizationEntity organization = OrganizationMapper.toEntity(request, createdBy);
        organization = organizationRepository.save(organization);
        log.info("Created local organization id={} externalId={}", organization.getId(), organization.getExternalId());

        int fileCount = fileNames == null ? 0 : fileNames.size();
        List<KycRecordEntity.DocumentInfo> documentInfos =
                OrganizationMapper.buildDocumentInfos(request, fileCount);
        String kycId = organization.getKycId();

        KycRecordEntity kycRecord = OrganizationMapper.toKycEntity(request, organization.getId(),
                kycId, documentInfos);
        kycRecordRepository.save(kycRecord);
        log.info("Created local KYC record kycId={} organizationId={}", kycId, organization.getId());

        organization.setStatus("ACTIVE");
        organization = organizationRepository.save(organization);

        return new CreateOrganizationResponse(
                OrganizationMapper.toResponse(organization),
                OrganizationMapper.toKycResponse(kycRecord),
                fileCount > 0
        );
    }

    @Override
    public OrganizationResponse getOrganizationById(UUID id) {
        OrganizationEntity entity = organizationRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.ORGANIZATION_NOT_FOUND,
                        "Organization not found: " + id));
        return OrganizationMapper.toResponse(entity);
    }

    @Override
    public OrganizationResponse updateOrganization(UUID id, CreateOrganizationRequest request) {
        OrganizationEntity entity = organizationRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.ORGANIZATION_NOT_FOUND,
                        "Organization not found: " + id));
        OrganizationEntity updated = OrganizationMapper.toEntity(request, entity.getCreatedBy());
        updated.setId(entity.getId());
        updated.setExternalId(entity.getExternalId());
        updated.setKycId(entity.getKycId());
        updated.setStatus(entity.getStatus());
        updated.setCreatedAt(entity.getCreatedAt());
        updated.setUpdatedAt(OffsetDateTime.now());
        updated = organizationRepository.save(updated);
        return OrganizationMapper.toResponse(updated);
    }

    @Override
    public void deleteOrganization(UUID id) {
        if (!organizationRepository.existsById(id)) {
            throw new ApplicationException(ErrorMessage.ORGANIZATION_NOT_FOUND,
                    "Organization not found: " + id);
        }
        organizationRepository.deleteById(id);
    }

    @Override
    public PageResponse<OrganizationPageItem> listMyOrganizations(String status, int page, int size,
                                                                  String sortBy, String sortDirection,
                                                                  UUID createdBy) {
        Sort sort = Sort.by(Sort.Direction.fromString(sortDirection), sortBy);
        Pageable pageable = PageRequest.of(page, size, sort);
        Page<OrganizationEntity> pageResult;
        if (status == null || status.isBlank()) {
            pageResult = organizationRepository.findAllByCreatedBy(createdBy, pageable);
        } else {
            pageResult = organizationRepository.findAllByCreatedByAndStatus(createdBy, status, pageable);
        }
        List<OrganizationPageItem> items = pageResult.getContent().stream()
                .map(this::toPageItem)
                .toList();
        return new PageResponse<>(items, pageResult.getNumber(), pageResult.getSize(),
                pageResult.getTotalElements(), pageResult.getTotalPages());
    }

    @Override
    public KycResponse getKycByOrganizationId(UUID organizationId) {
        KycRecordEntity kyc = kycRecordRepository.findByOrganizationId(organizationId)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.KYC_NOT_FOUND,
                        "KYC record not found for organization: " + organizationId));
        return OrganizationMapper.toKycResponse(kyc);
    }

    private OrganizationPageItem toPageItem(OrganizationEntity entity) {
        List<KycRecordEntity.DocumentInfo> docs = new java.util.ArrayList<>();
        if (entity.getKycId() != null && !entity.getKycId().isBlank()) {
            try {
                var kyc = kycRecordRepository.findByKycId(entity.getKycId());
                if (kyc.isPresent()) {
                    docs = kyc.get().getDocumentsList();
                }
            } catch (Exception ex) {
                log.warn("Could not load KYC documents for kycId={}: {}", entity.getKycId(), ex.getMessage());
            }
        }
        List<KycRecordEntity.DocumentInfo> finalDocs = docs;
        return new OrganizationPageItem(
                entity.getId(),
                entity.getExternalId(),
                entity.getLegalName(),
                entity.getTradeName(),
                entity.getTaxId(),
                entity.getCountryCode(),
                entity.getOrganizationType(),
                entity.getOrganizationTypeId(),
                entity.getIndustryCode(),
                entity.getStatus(),
                entity.getRiskLevel(),
                entity.getAddress(),
                entity.getPhone(),
                entity.getWebPage(),
                entity.getEmail(),
                entity.getRequiresEnhancedDd(),
                entity.getCreatedBy(),
                entity.getUpdatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedAt(),
                toDocumentDtos(finalDocs)
        );
    }

    private List<KycDocumentDto> toDocumentDtos(List<KycRecordEntity.DocumentInfo> infos) {
        if (infos == null || infos.isEmpty()) {
            return List.of();
        }
        List<KycDocumentDto> dtos = new java.util.ArrayList<>(infos.size());
        for (KycRecordEntity.DocumentInfo info : infos) {
            dtos.add(new KycDocumentDto(
                    info.documentId(),
                    info.documentCode(),
                    info.fileName(),
                    info.mimeType(),
                    info.fileSize(),
                    info.fileUrl()
            ));
        }
        return dtos;
    }
}
