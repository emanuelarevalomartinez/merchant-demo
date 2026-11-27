package com.merchant.core.modules.merchants.entity;

import com.fasterxml.jackson.databind.JsonNode;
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
import java.util.List;
import java.util.UUID;

@Entity
@Table(
        name = "merchant_settings",
        schema = "public",
        uniqueConstraints = @UniqueConstraint(name = "uk_merchant_settings_organization_id",
                columnNames = "organization_id")
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MerchantSettingsEntity {

    @Id
    @UuidGenerator
    @Column(name = "id", nullable = false, updatable = false,
            columnDefinition = "UUID DEFAULT gen_random_uuid()")
    private UUID id;

    @Column(name = "organization_id", nullable = false)
    private UUID organizationId;

    @Column(name = "business_description", length = 2000)
    private String businessDescription;

    @Column(name = "website_url", length = 255)
    private String websiteUrl;

    @Column(name = "support_email", length = 255)
    private String supportEmail;

    @Column(name = "support_phone", length = 20)
    private String supportPhone;

    @Column(name = "default_currency", length = 3)
    private String defaultCurrency;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "accepted_currencies", columnDefinition = "jsonb")
    private List<String> acceptedCurrencies;

    @Column(name = "max_transaction_amount")
    private Long maxTransactionAmount;

    @Column(name = "daily_transaction_limit")
    private Long dailyTransactionLimit;

    @Column(name = "monthly_transaction_limit")
    private Long monthlyTransactionLimit;

    @Column(name = "settlement_frequency", length = 20)
    private String settlementFrequency;

    @Column(name = "settlement_delay_days")
    private Integer settlementDelayDays;

    @Column(name = "requires_3ds")
    @ColumnDefault("false")
    private Boolean requires3Ds = false;

    @Column(name = "allows_recurring")
    @ColumnDefault("false")
    private Boolean allowsRecurring = false;

    @Column(name = "allows_refunds")
    @ColumnDefault("false")
    private Boolean allowsRefunds = false;

    @Column(name = "max_refund_window_days")
    private Integer maxRefundWindowDays;

    @JdbcTypeCode(SqlTypes.JSON)
    @Column(name = "notification_settings", columnDefinition = "jsonb")
    private JsonNode notificationSettings;

    @Column(name = "created_at", nullable = false, updatable = false)
    private OffsetDateTime createdAt;

    @Column(name = "updated_at", nullable = false)
    private OffsetDateTime updatedAt;

    @PrePersist
    void onCreate() {
        var now = OffsetDateTime.now();
        if (id == null) {
            id = UUID.randomUUID();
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
}
