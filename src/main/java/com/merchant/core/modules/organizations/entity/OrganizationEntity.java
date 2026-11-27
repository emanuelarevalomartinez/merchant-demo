package com.merchant.core.modules.organizations.entity;

import com.fasterxml.jackson.databind.JsonNode;
import com.merchant.core.shared.enums.CountryCode;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(
        name = "organizations",
        schema = "public",
        uniqueConstraints = {
                @UniqueConstraint(name = "uk_organizations_tax_id", columnNames = "tax_id"),
                @UniqueConstraint(name = "uk_organizations_external_id", columnNames = "external_id")
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrganizationEntity {

    @Id
    @UuidGenerator
    @Column(name = "id", nullable = false, updatable = false,
            columnDefinition = "UUID DEFAULT gen_random_uuid()")
    private UUID id;

    @Column(name = "external_id", length = 255, nullable = false, unique = true)
    private String externalId;

    @Column(name = "kyc_id", length = 255, unique = true)
    private String kycId;

    @Column(name = "legal_name", length = 255, nullable = false)
    private String legalName;

    @Column(name = "trade_name", length = 255)
    private String tradeName;

    @Column(name = "tax_id", length = 50, nullable = false)
    private String taxId;

    @Column(name = "country_code", length = 10, nullable = false)
    private String countryCode;

    @Column(name = "organization_type", length = 255, nullable = false)
    private String organizationType;

    @Column(name = "organization_type_id", length = 255)
    private String organizationTypeId;

    @Column(name = "industry_code", length = 10)
    private String industryCode;

    @Column(name = "address", length = 255)
    private String address;

    @Column(name = "phone", length = 255)
    private String phone;

    @Column(name = "web_page", length = 255)
    private String webPage;

    @Column(name = "email", length = 255)
    private String email;

    @Column(name = "status", length = 20, nullable = false)
    @ColumnDefault("'PENDING'")
    private String status = "PENDING";

    @Column(name = "risk_level", length = 20)
    private String riskLevel;

    @Column(name = "requires_enhanced_dd")
    @ColumnDefault("false")
    private Boolean requiresEnhancedDd = false;

    @Column(name = "rejection_reason", length = 255)
    private String rejectionReason;

    @Column(name = "currency", length = 10)
    private String currency;

    @Column(name = "created_by")
    private UUID createdBy;

    @Column(name = "updated_by")
    private UUID updatedBy;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "documents", columnDefinition = "jsonb")
    private JsonNode documents;

    public void setCountryCode(CountryCode countryCode) {
        this.countryCode = countryCode != null ? countryCode.getCode() : null;
    }

    public CountryCode getCountryCodeEnum() {
        return countryCode == null ? null : CountryCode.fromCode(countryCode);
    }

    @PrePersist
    void onCreate() {
        var now = OffsetDateTime.now();
        if (id == null) {
            id = UUID.randomUUID();
        }
        if (externalId == null) {
            externalId = UUID.randomUUID().toString();
        }
        if (kycId == null) {
            kycId = UUID.randomUUID().toString();
        }
        if (createdAt == null) {
            createdAt = now;
        }
        if (updatedAt == null) {
            updatedAt = now;
        }
    }

    @PreUpdate
    void onUpdate() {
        updatedAt = OffsetDateTime.now();
    }

    public record DocumentInfo(
            UUID documentId,
            String documentCode,
            String fileName,
            String mimeType,
            Long fileSize,
            String fileUrl
    ) {}

    public List<DocumentInfo> getDocumentsList() {
        if (documents == null || !documents.isArray()) {
            return new ArrayList<>();
        }
        List<DocumentInfo> list = new ArrayList<>();
        for (JsonNode node : documents) {
            list.add(new DocumentInfo(
                    node.hasNonNull("documentId") ? safeUuid(node.get("documentId").asText()) : UUID.randomUUID(),
                    node.hasNonNull("documentCode") ? node.get("documentCode").asText() : null,
                    node.hasNonNull("fileName") ? node.get("fileName").asText() : null,
                    node.hasNonNull("mimeType") ? node.get("mimeType").asText() : null,
                    node.hasNonNull("fileSize") && node.get("fileSize").canConvertToLong()
                            ? node.get("fileSize").asLong()
                            : null,
                    node.hasNonNull("fileUrl") ? node.get("fileUrl").asText() : null
            ));
        }
        return list;
    }

    private static UUID safeUuid(String value) {
        try {
            return UUID.fromString(value);
        } catch (IllegalArgumentException ex) {
            return UUID.randomUUID();
        }
    }
}
