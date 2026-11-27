package com.merchant.core.modules.contracts.controller;

import com.merchant.core.modules.contracts.dto.ContractRequest;
import com.merchant.core.modules.contracts.dto.ContractResponse;
import com.merchant.core.modules.contracts.service.ContractService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/contracts")
@RequiredArgsConstructor
public class ContractController {

    private final ContractService contractService;

    @PostMapping
    public ResponseEntity<ContractResponse> create(@Valid @RequestBody ContractRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contractService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<ContractResponse>> listByOrganization(
            @RequestParam UUID organizationId) {
        return ResponseEntity.ok(contractService.listByOrganization(organizationId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(contractService.getById(id));
    }

     
    @PostMapping("/generate/mock")
    public ResponseEntity<ContractResponse> generateMock(
            @RequestParam UUID organizationId,
            @RequestParam(required = false) UUID templateId,
            @RequestParam String title) {
        ContractResponse response = contractService.generateMock(organizationId, templateId, title);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        contractService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
