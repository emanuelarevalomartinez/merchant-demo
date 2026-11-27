package com.merchant.core.modules.organizations.mapper;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.merchant.core.modules.organizations.dto.*;
import com.merchant.core.modules.organizations.entity.KycRecordEntity;
import com.merchant.core.modules.organizations.entity.OrganizationEntity;
import com.merchant.core.shared.enums.CountryCode;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public final class OrganizationMapper {

    private static final ObjectMapper OBJECT_MAPPER = new ObjectMapper();

    private OrganizationMapper() {}

    public static OrganizationEntity toEntity(CreateOrganizationRequest request, UUID createdBy) {
        CountryCode countryCode = CountryCode.fromCode(request.countryCode());
        return OrganizationEntity.builder()
                .legalName(request.legalName())
                .tradeName(request.tradeName())
                .taxId(request.taxId())
                .countryCode(countryCode.getCode())
                .organizationType(request.organizationType())
                .organizationTypeId(request.organizationTypeId())
                .industryCode(request.industryCode())
                .address(request.address())
                .phone(request.phone())
                .webPage(request.webPage())
                .email(request.email())
                .status("PENDING")
                .createdBy(createdBy)
                .updatedBy(createdBy)
                .build();
    }

    public static OrganizationResponse toResponse(OrganizationEntity entity) {
        return new OrganizationResponse(
                entity.getId(),
                entity.getExternalId(),
                entity.getKycId(),
                entity.getLegalName(),
                entity.getTradeName(),
                entity.getTaxId(),
                entity.getCountryCode(),
                entity.getCountryCodeEnum() != null ? entity.getCountryCodeEnum().getName() : null,
                entity.getOrganizationType(),
                entity.getOrganizationTypeId(),
                entity.getIndustryCode(),
                entity.getAddress(),
                entity.getPhone(),
                entity.getWebPage(),
                entity.getEmail(),
                entity.getStatus(),
                entity.getRiskLevel(),
                entity.getRequiresEnhancedDd(),
                entity.getCreatedBy(),
                entity.getUpdatedBy(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static KycRecordEntity toKycEntity(CreateOrganizationRequest request, UUID organizationId,
                                              String kycId, List<KycRecordEntity.DocumentInfo> documents) {
        CountryCode countryCode = CountryCode.fromCode(request.countryCode());
        JsonNode documentsJson = toJson(documents);
        return KycRecordEntity.builder()
                .organizationId(organizationId)
                .kycId(kycId)
                .institutionTypeId(request.organizationTypeId())
                .taxId(request.taxId())
                .legalName(request.legalName())
                .industryCode(request.industryCode())
                .phone(request.phone())
                .webPage(request.webPage())
                .email(request.email())
                .address(request.address())
                .countryCode(countryCode.getCode())
                .organizationTypeId(request.organizationTypeId())
                .status("VERIFIED")
                .documents(documentsJson)
                .build();
    }

    public static KycResponse toKycResponse(KycRecordEntity entity) {
        return new KycResponse(
                entity.getId(),
                entity.getKycId(),
                entity.getOrganizationId(),
                entity.getInstitutionTypeId(),
                entity.getTaxId(),
                entity.getLegalName(),
                entity.getIndustryCode(),
                entity.getPhone(),
                entity.getWebPage(),
                entity.getEmail(),
                entity.getAddress(),
                entity.getCountryCode(),
                entity.getOrganizationTypeId(),
                entity.getStatus(),
                toDocumentDtos(entity.getDocumentsList()),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }

    public static List<KycRecordEntity.DocumentInfo> buildDocumentInfos(CreateOrganizationRequest request,
                                                                        int fileCount) {
        List<KycRecordEntity.DocumentInfo> infos = new ArrayList<>(fileCount);
        for (int i = 0; i < fileCount; i++) {
            String code = i < request.documentCodes().size() ? request.documentCodes().get(i) : null;
            String path = request.filePaths() != null && i < request.filePaths().size()
                    ? request.filePaths().get(i)
                    : null;
            String fileName = path != null ? path.substring(path.lastIndexOf('/') + 1)
                    : ("document-" + (i + 1) + ".pdf");
            infos.add(new KycRecordEntity.DocumentInfo(
                    UUID.randomUUID(),
                    code,
                    fileName,
                    "application/pdf",
                    null,
                    "/mock/documents/" + fileName
            ));
        }
        return infos;
    }

    private static JsonNode toJson(List<KycRecordEntity.DocumentInfo> documents) {
        if (documents == null || documents.isEmpty()) {
            return OBJECT_MAPPER.createArrayNode();
        }
        try {
            return OBJECT_MAPPER.valueToTree(documents);
        } catch (Exception ex) {
            return OBJECT_MAPPER.createArrayNode();
        }
    }

    private static List<KycDocumentDto> toDocumentDtos(List<KycRecordEntity.DocumentInfo> infos) {
        if (infos == null || infos.isEmpty()) {
            return List.of();
        }
        List<KycDocumentDto> dtos = new ArrayList<>(infos.size());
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
