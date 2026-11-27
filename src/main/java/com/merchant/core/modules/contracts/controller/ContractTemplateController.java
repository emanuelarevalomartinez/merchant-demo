package com.merchant.core.modules.contracts.controller;

import com.merchant.core.modules.contracts.dto.ContractTemplateRequest;
import com.merchant.core.modules.contracts.dto.ContractTemplateResponse;
import com.merchant.core.modules.contracts.service.ContractTemplateService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/contract-templates")
@RequiredArgsConstructor
public class ContractTemplateController {

    private final ContractTemplateService contractTemplateService;

    @PostMapping
    public ResponseEntity<ContractTemplateResponse> create(@Valid @RequestBody ContractTemplateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(contractTemplateService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<ContractTemplateResponse>> listAll() {
        return ResponseEntity.ok(contractTemplateService.listAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ContractTemplateResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(contractTemplateService.getById(id));
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<ContractTemplateResponse> getByCode(@PathVariable String code) {
        return ResponseEntity.ok(contractTemplateService.getByCode(code));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        contractTemplateService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
