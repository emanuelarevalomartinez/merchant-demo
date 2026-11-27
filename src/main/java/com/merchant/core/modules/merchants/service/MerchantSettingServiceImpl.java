package com.merchant.core.modules.merchants.service;

import com.merchant.core.modules.merchants.dto.CreateMerchantSettingRequest;
import com.merchant.core.modules.merchants.dto.MerchantSettingResponse;
import com.merchant.core.modules.merchants.entity.MerchantSettingsEntity;
import com.merchant.core.modules.merchants.repository.MerchantSettingRepository;
import com.merchant.core.shared.exceptions.ApplicationException;
import com.merchant.core.shared.exceptions.ErrorMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class MerchantSettingServiceImpl implements MerchantSettingService {

    private final MerchantSettingRepository merchantSettingRepository;

    @Override
    @Transactional
    public MerchantSettingResponse createOrganization(CreateMerchantSettingRequest request) {
        if (merchantSettingRepository.findByOrganizationId(request.organizationId()).isPresent()) {
            throw new ApplicationException(ErrorMessage.ORGANIZATION_TAX_ID_CONFLICT,
                    "Merchant settings already exist for organization: " + request.organizationId());
        }

        MerchantSettingsEntity entity = MerchantSettingsEntity.builder()
                .organizationId(request.organizationId())
                .businessDescription(request.businessDescription())
                .websiteUrl(request.webpage())
                .supportEmail(request.supportEmail())
                .supportPhone(request.supportPhone())
                .defaultCurrency(request.defaultCurrency())
                .acceptedCurrencies(request.acceptedCurrencies())
                .maxTransactionAmount(request.maxTransactionAmount())
                .dailyTransactionLimit(request.dailyTransactionLimit())
                .monthlyTransactionLimit(request.monthlyTransactionLimit())
                .settlementFrequency(request.settlementFrequency())
                .settlementDelayDays(request.settlementDelayDays())
                .requires3Ds(request.requires3ds())
                .allowsRecurring(request.allowsRecurring())
                .allowsRefunds(request.allowsRefunds())
                .maxRefundWindowDays(request.maxRefundWindowDays())
                .notificationSettings(request.notificationSettings())
                .build();
        entity = merchantSettingRepository.save(entity);
        log.info("Merchant settings created organizationId={}", entity.getOrganizationId());

        return toResponse(entity, "ACTIVE");
    }

    @Override
    @Transactional(readOnly = true)
    public List<MerchantSettingResponse> getMerchants() {
        return merchantSettingRepository.findAll().stream()
                .map(e -> toResponse(e, "ACTIVE"))
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public MerchantSettingResponse getCurrentMerchant(UUID organizationId) {
        return getByOrganizationId(organizationId)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.MERCHANT_NOT_FOUND,
                        "Merchant settings not found for organization: " + organizationId));
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<MerchantSettingResponse> getByOrganizationId(UUID organizationId) {
        return merchantSettingRepository.findByOrganizationId(organizationId)
                .map(e -> toResponse(e, "ACTIVE"));
    }

    @Override
    @Transactional
    public MerchantSettingResponse updateOrganization(UUID organizationId,
                                                      CreateMerchantSettingRequest request) {
        MerchantSettingsEntity entity = merchantSettingRepository.findByOrganizationId(organizationId)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.MERCHANT_NOT_FOUND,
                        "Merchant settings not found for organization: " + organizationId));
        entity.setBusinessDescription(request.businessDescription());
        entity.setWebsiteUrl(request.webpage());
        entity.setSupportEmail(request.supportEmail());
        entity.setSupportPhone(request.supportPhone());
        entity.setDefaultCurrency(request.defaultCurrency());
        entity.setAcceptedCurrencies(request.acceptedCurrencies());
        entity.setMaxTransactionAmount(request.maxTransactionAmount());
        entity.setDailyTransactionLimit(request.dailyTransactionLimit());
        entity.setMonthlyTransactionLimit(request.monthlyTransactionLimit());
        entity.setSettlementFrequency(request.settlementFrequency());
        entity.setSettlementDelayDays(request.settlementDelayDays());
        entity.setRequires3Ds(request.requires3ds());
        entity.setAllowsRecurring(request.allowsRecurring());
        entity.setAllowsRefunds(request.allowsRefunds());
        entity.setMaxRefundWindowDays(request.maxRefundWindowDays());
        entity.setNotificationSettings(request.notificationSettings());
        entity.setUpdatedAt(OffsetDateTime.now());
        entity = merchantSettingRepository.save(entity);
        return toResponse(entity, "ACTIVE");
    }

    @Override
    @Transactional
    public void deleteOrganization(UUID organizationId) {
        if (!merchantSettingRepository.existsById(organizationId)) {
            throw new ApplicationException(ErrorMessage.MERCHANT_NOT_FOUND,
                    "Merchant settings not found for organization: " + organizationId);
        }
        merchantSettingRepository.deleteById(organizationId);
    }

    private MerchantSettingResponse toResponse(MerchantSettingsEntity entity, String status) {
        return new MerchantSettingResponse(
                entity.getOrganizationId(),
                "Merchant " + entity.getOrganizationId(),
                status,
                entity.getBusinessDescription(),
                entity.getWebsiteUrl(),
                entity.getSupportEmail(),
                entity.getSupportPhone(),
                entity.getDefaultCurrency(),
                entity.getAcceptedCurrencies(),
                entity.getMaxTransactionAmount(),
                entity.getDailyTransactionLimit(),
                entity.getMonthlyTransactionLimit(),
                entity.getSettlementFrequency(),
                entity.getSettlementDelayDays(),
                entity.getRequires3Ds(),
                entity.getAllowsRecurring(),
                entity.getAllowsRefunds(),
                entity.getMaxRefundWindowDays(),
                entity.getNotificationSettings(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
