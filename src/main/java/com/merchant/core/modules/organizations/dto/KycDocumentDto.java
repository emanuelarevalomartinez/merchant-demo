package com.merchant.core.modules.organizations.dto;

import java.util.UUID;

 
public record KycDocumentDto(

         
        UUID documentId,

         
        String documentCode,

         
        String fileName,

         
        String mimeType,

         
        Long fileSize,

         
        String fileUrl

) {}
