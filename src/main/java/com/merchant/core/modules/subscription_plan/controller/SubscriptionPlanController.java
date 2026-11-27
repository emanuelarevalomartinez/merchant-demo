package com.merchant.core.modules.subscription_plan.controller;

import com.merchant.core.modules.subscription_plan.dto.SubscriptionPlanRequest;
import com.merchant.core.modules.subscription_plan.dto.SubscriptionPlanResponse;
import com.merchant.core.modules.subscription_plan.service.SubscriptionPlanService;
import com.merchant.core.shared.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/subscription-plans")
@RequiredArgsConstructor
public class SubscriptionPlanController {

    private final SubscriptionPlanService subscriptionPlanService;

    @PostMapping
    public ResponseEntity<SubscriptionPlanResponse> create(@Valid @RequestBody SubscriptionPlanRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(subscriptionPlanService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<SubscriptionPlanResponse>> listAll() {
        return ResponseEntity.ok(subscriptionPlanService.listAll());
    }

    @GetMapping("/paged")
    public ResponseEntity<PageResponse<SubscriptionPlanResponse>> listPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(subscriptionPlanService.listPaged(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<SubscriptionPlanResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(subscriptionPlanService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<SubscriptionPlanResponse> update(@PathVariable UUID id,
                                                           @Valid @RequestBody SubscriptionPlanRequest request) {
        return ResponseEntity.ok(subscriptionPlanService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        subscriptionPlanService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
