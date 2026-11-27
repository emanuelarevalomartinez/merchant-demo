package com.merchant.core.modules.holidays.repository;

import com.merchant.core.modules.holidays.entity.HolidayEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public interface HolidayRepository extends JpaRepository<HolidayEntity, UUID> {

    List<HolidayEntity> findByHolidayDate(LocalDate holidayDate);

    List<HolidayEntity> findByCountryCode(String countryCode);

    boolean existsByHolidayDate(LocalDate holidayDate);
}
