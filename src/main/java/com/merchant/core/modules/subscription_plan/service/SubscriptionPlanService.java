package com.merchant.core.modules.subscription_plan.service;

import com.merchant.core.modules.subscription_plan.dto.SubscriptionPlanRequest;
import com.merchant.core.modules.subscription_plan.dto.SubscriptionPlanResponse;
import com.merchant.core.shared.response.PageResponse;

import java.util.List;
import java.util.UUID;

public interface SubscriptionPlanService {
    SubscriptionPlanResponse create(SubscriptionPlanRequest request);
    SubscriptionPlanResponse getById(UUID id);
    SubscriptionPlanResponse update(UUID id, SubscriptionPlanRequest request);
    void delete(UUID id);
    List<SubscriptionPlanResponse> listAll();
    PageResponse<SubscriptionPlanResponse> listPaged(int page, int size);
}
