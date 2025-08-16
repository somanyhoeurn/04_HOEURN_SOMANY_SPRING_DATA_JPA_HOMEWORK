package com.kshrd.springdatajpahomework.controller;

import com.kshrd.springdatajpahomework.property.ProductProperty;
import com.kshrd.springdatajpahomework.base.BaseController;
import com.kshrd.springdatajpahomework.dto.request.ProductRequest;
import com.kshrd.springdatajpahomework.dto.response.ApiResponse;
import com.kshrd.springdatajpahomework.dto.response.PaginatedResponse;
import com.kshrd.springdatajpahomework.dto.response.ProductResponse;
import com.kshrd.springdatajpahomework.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/products")
@Tag(name = "Product")
public class ProductController extends BaseController {

    private final ProductService productService;

    @PostMapping
    @Operation(summary = "Create a new product")
    public ResponseEntity<ApiResponse<ProductResponse>> createProduct(@RequestBody @Valid ProductRequest productRequest) {
        return createResponse("Product has been created successfully.",
                HttpStatus.CREATED,
                productService.createProduct(productRequest));
    }

    @GetMapping
    @Operation(summary = "Get paginated list of products")
    public ResponseEntity<ApiResponse<PaginatedResponse<ProductResponse>>> getAllProducts(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            ProductProperty property,
            Sort.Direction direction
    ){
        return response("Product list retrieved successfully.",productService.getAllProducts(page,size,property,direction));
    }

    @PutMapping("/{product-id}")
    @Operation(summary = "Update product by ID")
    public ResponseEntity<ApiResponse<ProductResponse>> updateProductById(@PathVariable("product-id") @Positive Long productId, @RequestBody @Valid ProductRequest productRequest) {
        return response("Product has been updated successfully.",productService.updateProductById(productId,productRequest));
    }

    @GetMapping("/{product-id}")
    @Operation(summary = "Get product by ID")
    public ResponseEntity<ApiResponse<ProductResponse>> getProductById(@PathVariable("product-id") @Positive Long productId) {
        return response("Product details retrieved successfully.",productService.getProductById(productId));
    }

    @DeleteMapping
    @Operation(summary = "Delete product by ID")
    public ResponseEntity<ApiResponse<Object>> deleteProductById(@Positive Long productId) {
        productService.deleteProductById(productId);
        return responseForDelete("Product has been deleted successfully.");
    }

}
