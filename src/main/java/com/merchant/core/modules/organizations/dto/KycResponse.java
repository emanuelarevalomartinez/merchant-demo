package com.merchant.core.modules.organizations.dto;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

 
public record KycResponse(

         
        UUID id,

         
        String kycId,

         
        UUID organizationId,

         
        String institutionTypeId,

         
        String taxId,

         
        String legalName,

         
        String industryCode,

         
        String phone,

         
        String webPage,

         
        String email,

         
        String address,

         
        String countryCode,

         
        String organizationTypeId,

         
        String status,

         
        List<KycDocumentDto> documents,

         
        OffsetDateTime createdAt,

         
        OffsetDateTime updatedAt

) {}
