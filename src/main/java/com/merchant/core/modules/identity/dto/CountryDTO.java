package com.merchant.core.modules.identity.dto;

import com.merchant.core.shared.enums.CountryCode;

public record CountryDTO(
        String code,
        String name
) {
    public CountryDTO(CountryCode countryCode) {
        this(countryCode.getCode(), countryCode.getName());
    }
}
