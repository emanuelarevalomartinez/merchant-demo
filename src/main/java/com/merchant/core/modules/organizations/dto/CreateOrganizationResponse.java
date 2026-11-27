package com.merchant.core.modules.organizations.dto;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.UUID;

 
public record CreateOrganizationResponse(

         
        OrganizationResponse organization,

         
        KycResponse kyc,

         
        boolean documentsUploaded

) {}
