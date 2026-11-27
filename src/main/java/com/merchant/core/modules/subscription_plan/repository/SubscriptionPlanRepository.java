package com.merchant.core.modules.subscription_plan.repository;

import com.merchant.core.modules.subscription_plan.entity.SubscriptionPlanEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface SubscriptionPlanRepository extends JpaRepository<SubscriptionPlanEntity, UUID> {

    Optional<SubscriptionPlanEntity> findByCode(String code);

    boolean existsByCode(String code);
}
