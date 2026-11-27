package com.merchant.core.modules.organizations.dto;

import com.merchant.core.shared.enums.CountryCode;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

 
public record OrganizationResponse(

         
        UUID id,

         
        String externalId,

         
        String kycId,

         
        String legalName,

         
        String tradeName,

         
        String taxId,

         
        String countryCode,

         
        String countryName,

         
        String organizationType,

         
        String organizationTypeId,

         
        String industryCode,

         
        String address,

         
        String phone,

         
        String webPage,

         
        String email,

         
        String status,

         
        String riskLevel,

         
        Boolean requiresEnhancedDd,

         
        UUID createdBy,

         
        UUID updatedBy,

         
        OffsetDateTime createdAt,

         
        OffsetDateTime updatedAt

) {}
