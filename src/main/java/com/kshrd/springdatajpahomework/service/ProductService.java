package com.kshrd.springdatajpahomework.service;

import com.kshrd.springdatajpahomework.property.ProductProperty;
import com.kshrd.springdatajpahomework.dto.request.ProductRequest;
import com.kshrd.springdatajpahomework.dto.response.PaginatedResponse;
import com.kshrd.springdatajpahomework.dto.response.ProductResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.data.domain.Sort;

public interface ProductService {
    ProductResponse createProduct(@Valid ProductRequest productRequest);

    PaginatedResponse<ProductResponse> getAllProducts(int page, int size, ProductProperty property, Sort.Direction direction);

    ProductResponse updateProductById(@Positive Long productId, @Valid ProductRequest productRequest);

    ProductResponse getProductById(@Positive Long productId);

    void deleteProductById(@Positive Long productId);
}
