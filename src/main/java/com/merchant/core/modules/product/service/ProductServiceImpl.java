package com.merchant.core.modules.product.service;

import com.merchant.core.modules.category.repository.CategoryRepository;
import com.merchant.core.modules.product.dto.ProductRequest;
import com.merchant.core.modules.product.dto.ProductResponse;
import com.merchant.core.modules.product.entity.ProductEntity;
import com.merchant.core.modules.product.repository.ProductRepository;
import com.merchant.core.shared.exceptions.ApplicationException;
import com.merchant.core.shared.exceptions.ErrorMessage;
import com.merchant.core.shared.response.PageResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    @Override
    @Transactional
    public ProductResponse create(ProductRequest request) {
        if (productRepository.existsBySku(request.sku())) {
            throw new ApplicationException(ErrorMessage.PRODUCT_NOT_FOUND,
                    "Product SKU already exists: " + request.sku());
        }
        if (!categoryRepository.existsById(request.categoryId())) {
            throw new ApplicationException(ErrorMessage.CATEGORY_NOT_FOUND,
                    "Category not found: " + request.categoryId());
        }
        ProductEntity entity = ProductEntity.builder()
                .categoryId(request.categoryId())
                .sku(request.sku())
                .name(request.name())
                .description(request.description())
                .price(request.price())
                .stockQuantity(request.stockQuantity())
                .unitOfMeasure(request.unitOfMeasure())
                .build();
        entity = productRepository.save(entity);
        return toResponse(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public ProductResponse getById(UUID id) {
        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.PRODUCT_NOT_FOUND,
                        "Product not found: " + id));
        return toResponse(entity);
    }

    @Override
    @Transactional
    public ProductResponse update(UUID id, ProductRequest request) {
        ProductEntity entity = productRepository.findById(id)
                .orElseThrow(() -> new ApplicationException(ErrorMessage.PRODUCT_NOT_FOUND,
                        "Product not found: " + id));
        if (!categoryRepository.existsById(request.categoryId())) {
            throw new ApplicationException(ErrorMessage.CATEGORY_NOT_FOUND,
                    "Category not found: " + request.categoryId());
        }
        entity.setCategoryId(request.categoryId());
        entity.setSku(request.sku());
        entity.setName(request.name());
        entity.setDescription(request.description());
        entity.setPrice(request.price());
        entity.setStockQuantity(request.stockQuantity());
        entity.setUnitOfMeasure(request.unitOfMeasure());
        entity = productRepository.save(entity);
        return toResponse(entity);
    }

    @Override
    @Transactional
    public void delete(UUID id) {
        if (!productRepository.existsById(id)) {
            throw new ApplicationException(ErrorMessage.PRODUCT_NOT_FOUND,
                    "Product not found: " + id);
        }
        productRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ProductResponse> listAll() {
        return productRepository.findAll().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public PageResponse<ProductResponse> listPaged(int page, int size) {
        Page<ProductEntity> result = productRepository.findAll(
                PageRequest.of(page, size, Sort.by("name").ascending()));
        List<ProductResponse> content = result.getContent().stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
        return new PageResponse<>(content, result.getNumber(), result.getSize(),
                result.getTotalElements(), result.getTotalPages());
    }

    private ProductResponse toResponse(ProductEntity entity) {
        return new ProductResponse(
                entity.getId(),
                entity.getCategoryId(),
                entity.getSku(),
                entity.getName(),
                entity.getDescription(),
                entity.getPrice(),
                entity.getStockQuantity(),
                entity.getUnitOfMeasure(),
                entity.getActive(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}
