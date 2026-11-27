package com.merchant.core.modules.merchants.controller;

import com.merchant.core.modules.merchants.dto.CreateMerchantSettingRequest;
import com.merchant.core.modules.merchants.dto.MerchantSettingResponse;
import com.merchant.core.modules.merchants.service.MerchantSettingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/merchants")
@RequiredArgsConstructor
public class MerchantController {

    private final MerchantSettingService merchantSettingService;

    @PostMapping
    public ResponseEntity<MerchantSettingResponse> create(
            @Valid @RequestBody CreateMerchantSettingRequest request) {
        MerchantSettingResponse response = merchantSettingService.createOrganization(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<MerchantSettingResponse>> list() {
        List<MerchantSettingResponse> response = merchantSettingService.getMerchants();
        return ResponseEntity.ok(response);
    }

    @GetMapping("/current/{organizationId}")
    public ResponseEntity<MerchantSettingResponse> current(
            @PathVariable("organizationId") UUID organizationId) {
        MerchantSettingResponse response = merchantSettingService.getCurrentMerchant(organizationId);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/{organizationId}")
    public ResponseEntity<MerchantSettingResponse> getByOrganization(
            @PathVariable("organizationId") UUID organizationId) {
        return merchantSettingService.getByOrganizationId(organizationId)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/{organizationId}")
    public ResponseEntity<MerchantSettingResponse> update(
            @PathVariable("organizationId") UUID organizationId,
            @Valid @RequestBody CreateMerchantSettingRequest request) {
        MerchantSettingResponse response = merchantSettingService.updateOrganization(organizationId, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{organizationId}")
    public ResponseEntity<Void> delete(
            @PathVariable("organizationId") UUID organizationId) {
        merchantSettingService.deleteOrganization(organizationId);
        return ResponseEntity.noContent().build();
    }
}
