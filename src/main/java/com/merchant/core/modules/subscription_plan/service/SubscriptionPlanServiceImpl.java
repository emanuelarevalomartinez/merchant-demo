package com.merchant.core.modules.subscription_plan.service;

import com.merchant.core.modules.subscription_plan.dto.SubscriptionPlanRequest;
import com.merchant.core.modules.subscription_plan.dto.SubscriptionPlanResponse;
import com.merchant.core.modules.subscription_plan.entity.SubscriptionPlanEntity;
import com.merchant.core.modules.subscription_plan.repository.SubscriptionPlanRepository;
import com.merchant.core.shared.exceptions.ApplicationException;
import com.merchant.core.shared.exceptions.ErrorMessage;
import com.merchant.core.shared.response.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class SubscriptionPlanServiceImpl implements SubscriptionPlanService {

    private final SubscriptionPlanRepository subscriptionPlanRepository;

    @Override
    @Transactional
    public SubscriptionPlanResponse create(SubscriptionPlanRequest request) {
        if (subscriptionPlanRepository.existsByCode(request.code())) {
            throw new ApplicationException(ErrorMessage.SUBSCRIPTION_PLAN_NOT_FOUND,
                    "Subscription plan code already exists: " + request.code());
        }
        SubscriptionPlanEntity entity = SubscriptionPlanEntity.builder()
                .name(request.name())
                .code(request.code())
                .description(request.description())
                .price(request.price())
                .currency(request.currency())
                .interval(request.interval())
                .trialDays(request.trialDays())
                .features(request.features())
                .build();
        entity = subscriptionPlanRepository.save(entity);
        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public SubscriptionPlanResponse getById(UUID id) {
        SubscriptionPlanEntity entity = subscriptionPlanRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.SUBSCRIPTION_PLAN_NOT_FOUND,
                        "Subscription plan not found: " + id));
        return toResponse(entity);
    }

    @Override
    @Transactional
    public SubscriptionPlanResponse update(UUID id, SubscriptionPlanRequest request) {
        SubscriptionPlanEntity entity = subscriptionPlanRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.SUBSCRIPTION_PLAN_NOT_FOUND,
                        "Subscription plan not found: " + id));
        entity.setName(request.name());
        entity.setCode(request.code());
        entity.setDescription(request.description());
        entity.setPrice(request.price());
        entity.setCurrency(request.currency());
        entity.setInterval(request.interval());
        entity.setTrialDays(request.trialDays());
        entity.setFeatures(request.features());
        entity = subscriptionPlanRepository.save(entity);
        return toResponse(entity);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!subscriptionPlanRepository.existsById(id)) {
            throw new ApplicationException(ErrorMessage.SUBSCRIPTION_PLAN_NOT_FOUND,
                    "Subscription plan not found: " + id);
        }
        subscriptionPlanRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<SubscriptionPlanResponse> listAll() {
        return subscriptionPlanRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<SubscriptionPlanResponse> listPaged(int page, int size) {
        Page<SubscriptionPlanEntity> result = subscriptionPlanRepository.findAll(
                PageRequest.of(page, size, Sort.by("name").ascending()));
        List<SubscriptionPlanResponse> content = result.getContent().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
        return new PageResponse<>(content, result.getNumber(), result.getSize(),
                result.getTotalElements(), result.getTotalPages());
    }

    private SubscriptionPlanResponse toResponse(SubscriptionPlanEntity entity) {
        return new SubscriptionPlanResponse(
                entity.getId(),
                entity.getName(),
                entity.getCode(),
                entity.getDescription(),
                entity.getPrice(),
                entity.getCurrency(),
                entity.getInterval(),
                entity.getTrialDays(),
                entity.getFeatures(),
                entity.getActive(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
