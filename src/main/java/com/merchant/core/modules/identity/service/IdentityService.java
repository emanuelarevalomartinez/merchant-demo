package com.merchant.core.modules.identity.service;

import com.merchant.core.modules.identity.dto.CountryDTO;
import com.merchant.core.shared.enums.CountryCode;

import java.util.List;
import java.util.stream.Collectors;

public interface IdentityService {
    List<CountryDTO> getCountries();
    String resolveCountryIdByCode(String isoCode);
}
