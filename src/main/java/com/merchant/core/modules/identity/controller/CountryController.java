package com.merchant.core.modules.identity.controller;

import com.merchant.core.modules.identity.dto.CountryDTO;
import com.merchant.core.modules.identity.service.IdentityService;
import com.merchant.core.shared.enums.CountryCode;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/identity/countries")
@RequiredArgsConstructor
public class CountryController {

    private final IdentityService identityService;

    @GetMapping
    public ResponseEntity<List<CountryDTO>> getCountries() {
        List<CountryDTO> countries = identityService.getCountries();
        return ResponseEntity.ok(countries);
    }

    @GetMapping("/codes")
    public ResponseEntity<List<String>> getCountryCodes() {
        List<String> codes = java.util.Arrays.stream(CountryCode.values())
                .map(CountryCode::getCode)
                .collect(Collectors.toList());
        return ResponseEntity.ok(codes);
    }
}
