package com.merchant.core.modules.holidays.service;

import com.merchant.core.modules.holidays.dto.HolidayRequest;
import com.merchant.core.modules.holidays.dto.HolidayResponse;
import com.merchant.core.modules.holidays.entity.HolidayEntity;
import com.merchant.core.modules.holidays.repository.HolidayRepository;
import com.merchant.core.shared.exceptions.ApplicationException;
import com.merchant.core.shared.exceptions.ErrorMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Slf4j
@Service
@RequiredArgsConstructor
public class HolidayService {

    private final HolidayRepository holidayRepository;

    @Transactional
    public HolidayResponse create(HolidayRequest request) {
        if (holidayRepository.existsByHolidayDate(request.holidayDate())) {
            throw new ApplicationException(ErrorMessage.HOLIDAY_NOT_FOUND,
                    "Holiday already exists for date: " + request.holidayDate());
        }
        HolidayEntity entity = HolidayEntity.builder()
                .holidayDate(request.holidayDate())
                .name(request.name())
                .description(request.description())
                .countryCode(request.countryCode())
                .type(request.type())
                .build();
        entity = holidayRepository.save(entity);
        return toResponse(entity);
    }

    @Transactional(readOnly = true)
    public HolidayResponse getById(UUID id) {
        HolidayEntity entity = holidayRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.HOLIDAY_NOT_FOUND,
                        "Holiday not found: " + id));
        return toResponse(entity);
    }

    @Transactional(readOnly = true)
    public List<HolidayResponse> listAll() {
        return holidayRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public List<HolidayResponse> listByCountry(String countryCode) {
        return holidayRepository.findByCountryCode(countryCode).stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Transactional
    public void delete(UUID id) {
        if (!holidayRepository.existsById(id)) {
            throw new ApplicationException(ErrorMessage.HOLIDAY_NOT_FOUND,
                    "Holiday not found: " + id);
        }
        holidayRepository.deleteById(id);
    }

     
    @Transactional
    public List<HolidayResponse> importHolidaysMock(String countryCode, int year) {
        log.info("Mock holiday import for country={} year={}", countryCode, year);
        List<HolidayResponse> demo = List.of(
                new HolidayResponse(null, LocalDate.of(year, 1, 1), "New Year's Day",
                        "Start of the calendar year", countryCode, "NATIONAL", null, null),
                new HolidayResponse(null, LocalDate.of(year, 12, 25), "Christmas Day",
                        "Christmas holiday", countryCode, "NATIONAL", null, null),
                new HolidayResponse(null, LocalDate.of(year, 12, 31), "New Year's Eve",
                        "End of the calendar year", countryCode, "NATIONAL", null, null)
        );
        return demo.stream()
                .filter(h -> holidayRepository.findByHolidayDate(h.holidayDate()).isEmpty())
                .map(h -> {
                    HolidayEntity entity = HolidayEntity.builder()
                            .holidayDate(h.holidayDate())
                            .name(h.name())
                            .description(h.description())
                            .countryCode(h.countryCode())
                            .type(h.type())
                            .build();
                    return toResponse(holidayRepository.save(entity));
                })
                .collect(Collectors.toList());
    }

     
    public String getTemplateUrl() {
        return "mock://templates/holidays-template.csv";
    }

    private HolidayResponse toResponse(HolidayEntity entity) {
        return new HolidayResponse(
                entity.getId(),
                entity.getHolidayDate(),
                entity.getName(),
                entity.getDescription(),
                entity.getCountryCode(),
                entity.getType(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
