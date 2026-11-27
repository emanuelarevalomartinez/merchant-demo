package com.merchant.core.modules.category.repository;

import com.merchant.core.modules.category.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<CategoryEntity, UUID> {

    Optional<CategoryEntity> findByCode(String code);

    boolean existsByCode(String code);
}
