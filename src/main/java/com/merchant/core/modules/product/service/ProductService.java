package com.merchant.core.modules.product.service;

import com.merchant.core.modules.product.dto.ProductRequest;
import com.merchant.core.modules.product.dto.ProductResponse;
import com.merchant.core.shared.response.PageResponse;

import java.util.List;
import java.util.UUID;

public interface ProductService {
    ProductResponse create(ProductRequest request);
    ProductResponse getById(UUID id);
    ProductResponse update(UUID id, ProductRequest request);
    void delete(UUID id);
    List<ProductResponse> listAll();
    PageResponse<ProductResponse> listPaged(int page, int size);
}
