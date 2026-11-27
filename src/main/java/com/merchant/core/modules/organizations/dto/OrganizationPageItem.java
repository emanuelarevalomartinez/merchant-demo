package com.merchant.core.modules.organizations.dto;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

 
public record OrganizationPageItem(

         
        UUID id,

         
        String externalId,

         
        String legalName,

         
        String tradeName,

         
        String taxId,

         
        String countryCode,

         
        String organizationType,

         
        String organizationTypeId,

         
        String industryCode,

         
        String status,

         
        String riskLevel,

         
        String address,

         
        String phone,

         
        String webPage,

         
        String email,

         
        Boolean requiresEnhancedDd,

         
        UUID createdBy,

         
        UUID updatedBy,

         
        OffsetDateTime createdAt,

         
        OffsetDateTime updatedAt,

         
        List<KycDocumentDto> documents

) {}
