package com.merchant.core.modules.category.service;

import com.merchant.core.modules.category.dto.CategoryRequest;
import com.merchant.core.modules.category.dto.CategoryResponse;
import com.merchant.core.shared.response.PageResponse;

import java.util.List;
import java.util.UUID;

public interface CategoryService {
    CategoryResponse create(CategoryRequest request);
    CategoryResponse getById(UUID id);
    CategoryResponse update(UUID id, CategoryRequest request);
    void delete(UUID id);
    List<CategoryResponse> listAll();
    PageResponse<CategoryResponse> listPaged(int page, int size);
}
