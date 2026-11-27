package com.merchant.core.modules.holidays.controller;

import com.merchant.core.modules.holidays.dto.HolidayRequest;
import com.merchant.core.modules.holidays.dto.HolidayResponse;
import com.merchant.core.modules.holidays.service.HolidayService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.Map;
import java.util.HashMap;

@RestController
@RequestMapping("/holidays")
@RequiredArgsConstructor
public class HolidayController {

    private final HolidayService holidayService;

    @PostMapping
    public ResponseEntity<HolidayResponse> create(@Valid @RequestBody HolidayRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(holidayService.create(request));
    }

    @GetMapping
    public ResponseEntity<List<HolidayResponse>> listAll() {
        return ResponseEntity.ok(holidayService.listAll());
    }

    @GetMapping("/country/{countryCode}")
    public ResponseEntity<List<HolidayResponse>> listByCountry(@PathVariable String countryCode) {
        return ResponseEntity.ok(holidayService.listByCountry(countryCode));
    }

    @GetMapping("/{id}")
    public ResponseEntity<HolidayResponse> getById(@PathVariable UUID id) {
        return ResponseEntity.ok(holidayService.getById(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        holidayService.delete(id);
        return ResponseEntity.noContent().build();
    }

     
    @PostMapping("/import/mock")
    public ResponseEntity<List<HolidayResponse>> importMock(
            @RequestParam String countryCode,
            @RequestParam(defaultValue = "2026") int year) {
        List<HolidayResponse> imported = holidayService.importHolidaysMock(countryCode, year);
        return ResponseEntity.status(HttpStatus.CREATED).body(imported);
    }

     
    @GetMapping("/template")
    public ResponseEntity<Map<String, String>> getTemplate() {
        Map<String, String> body = new HashMap<>();
        body.put("templateUrl", holidayService.getTemplateUrl());
        body.put("message", "Holiday template is provided as a mock URL; no file is stored on the server.");
        return ResponseEntity.ok(body);
    }
}
