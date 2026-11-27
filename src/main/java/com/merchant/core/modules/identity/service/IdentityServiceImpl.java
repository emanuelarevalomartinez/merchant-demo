package com.merchant.core.modules.identity.service;

import com.merchant.core.modules.identity.dto.CountryDTO;
import com.merchant.core.shared.enums.CountryCode;
import com.merchant.core.shared.exceptions.ApplicationException;
import com.merchant.core.shared.exceptions.ErrorMessage;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class IdentityServiceImpl implements IdentityService {

    @Override
    public List<CountryDTO> getCountries() {
        return java.util.Arrays.stream(CountryCode.values())
                .map(CountryDTO::new)
                .collect(Collectors.toList());
    }

    @Override
    public String resolveCountryIdByCode(String isoCode) {
        if (isoCode == null || isoCode.isBlank()) {
            throw new ApplicationException(ErrorMessage.COUNTRY_NOT_SUPPORTED, "countryCode is required");
        }
        if (!CountryCode.isValid(isoCode)) {
            throw new ApplicationException(ErrorMessage.COUNTRY_NOT_SUPPORTED,
                    "Country code '" + isoCode + "' is not supported");
        }
        return isoCode.trim().toUpperCase();
    }
}
