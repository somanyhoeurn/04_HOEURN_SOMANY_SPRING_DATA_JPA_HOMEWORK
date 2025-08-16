package com.kshrd.springdatajpahomework.service.serviceImp;

import com.kshrd.springdatajpahomework.property.ProductProperty;
import com.kshrd.springdatajpahomework.dto.request.ProductRequest;
import com.kshrd.springdatajpahomework.dto.response.PaginatedResponse;
import com.kshrd.springdatajpahomework.dto.response.Pagination;
import com.kshrd.springdatajpahomework.dto.response.ProductResponse;
import com.kshrd.springdatajpahomework.exception.NotFoundException;
import com.kshrd.springdatajpahomework.model.Product;
import com.kshrd.springdatajpahomework.repository.ProductRepository;
import com.kshrd.springdatajpahomework.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductServiceImp implements ProductService {

    private final ProductRepository productRepository;

    @Override
    public ProductResponse createProduct(ProductRequest productRequest) {
        return productRepository.save(productRequest.toEntity()).toResponse();
    }

    @Override
    public PaginatedResponse<ProductResponse> getAllProducts(int page, int size, ProductProperty property, Sort.Direction direction) {
        Page<Product> productPage = productRepository.findAll(PageRequest.of(page-1, size, Sort.by(direction,property.getField())));
        return PaginatedResponse.<ProductResponse>builder()
                .items(productPage.getContent().stream().map(Product::toResponse).collect(Collectors.toList()))
                .pagination(new Pagination(productPage))
                .build();
    }

    @Override
    public ProductResponse updateProductById(Long productId, ProductRequest productRequest) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new NotFoundException("Product not found with id: " + productId));
        product.setName(productRequest.getName());
        product.setUnitPrice(productRequest.getUnitPrice());
        product.setDescription(productRequest.getDescription());
        return productRepository.save(product).toResponse();
    }

    @Override
    public ProductResponse getProductById(Long productId) {
        Product product = productRepository.findById(productId).orElseThrow(() -> new NotFoundException("Product not found with id: " + productId));
        return product.toResponse();
    }

    @Override
    public void deleteProductById(Long productId) {
        productRepository.findById(productId).orElseThrow(() -> new NotFoundException("Product not found with id: " + productId));
        productRepository.deleteById(productId);
    }
}
