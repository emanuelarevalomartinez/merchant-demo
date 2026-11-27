package com.merchant.core.modules.organizations.controller;

import com.merchant.core.modules.organizations.dto.CreateOrganizationRequest;
import com.merchant.core.modules.organizations.dto.CreateOrganizationResponse;
import com.merchant.core.modules.organizations.dto.OrganizationPageItem;
import com.merchant.core.modules.organizations.dto.OrganizationResponse;
import com.merchant.core.modules.organizations.dto.KycResponse;
import com.merchant.core.modules.organizations.service.OrganizationService;
import com.merchant.core.shared.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/organizations")
@RequiredArgsConstructor
public class OrganizationController {

    private final OrganizationService organizationService;

    @PostMapping(value = "/new", consumes = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<CreateOrganizationResponse> newOrganization(
            @Valid @RequestBody CreateOrganizationRequest request) {

        UUID createdBy = UUID.fromString("00000000-0000-0000-0000-000000000001");

        // Documents are mocked in this demo: no files are stored on the server.
        // filePaths inside the request are stored as references only.
        CreateOrganizationResponse response = organizationService.createOrganization(request, List.of(), createdBy);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrganizationResponse> getOrganization(@PathVariable UUID id) {
        OrganizationResponse response = organizationService.getOrganizationById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/me")
    public ResponseEntity<PageResponse<OrganizationPageItem>> listMyOrganizations(
            @RequestParam(value = "status", required = false, defaultValue = "") String status,
            @RequestParam(value = "page", required = false, defaultValue = "0") int page,
            @RequestParam(value = "size", required = false, defaultValue = "10") int size,
            @RequestParam(value = "sortBy", required = false, defaultValue = "createdAt") String sortBy,
            @RequestParam(value = "sortDirection", required = false, defaultValue = "desc") String sortDirection) {

        UUID createdBy = UUID.fromString("00000000-0000-0000-0000-000000000001");
        PageResponse<OrganizationPageItem> response = organizationService.listMyOrganizations(
                status, page, size, sortBy, sortDirection, createdBy);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrganizationResponse> updateOrganization(@PathVariable UUID id,
                                                                   @Valid @RequestBody CreateOrganizationRequest request) {
        OrganizationResponse response = organizationService.updateOrganization(id, request);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteOrganization(@PathVariable UUID id) {
        organizationService.deleteOrganization(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{id}/kyc")
    public ResponseEntity<KycResponse> getKyc(@PathVariable UUID id) {
        KycResponse response = organizationService.getKycByOrganizationId(id);
        return ResponseEntity.ok(response);
    }
}
