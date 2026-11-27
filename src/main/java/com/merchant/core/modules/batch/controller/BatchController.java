package com.merchant.core.modules.batch.controller;

import com.merchant.core.modules.batch.dto.BatchRequest;
import com.merchant.core.modules.batch.dto.BatchResponse;
import com.merchant.core.modules.batch.service.BatchService;
import com.merchant.core.shared.response.PageResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/batches")
@RequiredArgsConstructor
public class BatchController {

    private final BatchService batchService;

    @PostMapping
    public ResponseEntity<BatchResponse> create(@Valid @RequestBody BatchRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(batchService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<BatchResponse>> listAll() {
        return ResponseEntity.ok(batchService.listAll());
    }

    @GetMapping("/paged")
    public ResponseEntity<PageResponse<BatchResponse>> listPaged(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {
        return ResponseEntity.ok(batchService.listPaged(page, size));
    }

    @GetMapping("/{id}")
    public ResponseEntity<BatchResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(batchService.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<BatchResponse> update(@PathVariable UUID id,
                                                @Valid @RequestBody BatchRequest request) {
        return ResponseEntity.ok(batchService.update(id, request));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        batchService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
