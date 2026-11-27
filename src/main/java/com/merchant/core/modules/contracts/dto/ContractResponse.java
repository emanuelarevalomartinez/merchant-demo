package com.merchant.core.modules.contracts.dto;

import java.time.LocalDateTime;
import java.util.UUID;

 
public record ContractResponse(

        UUID id,

        String contractNumber,

        UUID organizationId,

        UUID templateId,

        String title,

        String content,

        String status,

        LocalDateTime signedAt,

        UUID signedBy,

        String pdfUrl,

        LocalDateTime createdAt,

        LocalDateTime updatedAt

) {}
