package com.kshrd.springdatajpahomework.controller;

import com.kshrd.springdatajpahomework.property.CustomerProperty;
import com.kshrd.springdatajpahomework.base.BaseController;
import com.kshrd.springdatajpahomework.dto.request.CustomerRequest;
import com.kshrd.springdatajpahomework.dto.response.ApiResponse;
import com.kshrd.springdatajpahomework.dto.response.CustomerResponse;
import com.kshrd.springdatajpahomework.dto.response.PaginatedResponse;
import com.kshrd.springdatajpahomework.service.CustomerService;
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
@RequestMapping("/api/v1/customers")
@Tag(name = "Customer")
public class CustomerController extends BaseController {

    private final CustomerService customerService;

    @PostMapping
    @Operation(summary = "Create a new customer")
    public ResponseEntity<ApiResponse<CustomerResponse>> createCustomer(@RequestBody @Valid CustomerRequest customerRequest) {
        return createResponse("Customer has been created successfully.", HttpStatus.CREATED,customerService.createCustomer(customerRequest));
    }

    @GetMapping
    @Operation(summary = "Get paginated list of customers",description = "Fetch all products with pagination")
    public ResponseEntity<ApiResponse<PaginatedResponse<CustomerResponse>>> getAllCustomers(
            @RequestParam(defaultValue = "1") int page,
            @RequestParam(defaultValue = "10") int size,
            CustomerProperty property,
            Sort.Direction direction
            ) {
        return response("Customer list retrieved successfully.",customerService.getAllCustomers(page,size,property,direction));
    }

    @PutMapping("/{customer-id}")
    @Operation(summary = "Update existing customer by ID")
    public ResponseEntity<ApiResponse<CustomerResponse>> updateCustomerById(@PathVariable("customer-id") @Positive Long customerId, @RequestBody @Valid CustomerRequest customerRequest) {
        return response("Customer has been updated successfully.",customerService.updateCustomerById(customerId,customerRequest));
    }

    @GetMapping("/{customer-id}")
    @Operation(summary = "Get customer by ID")
    public ResponseEntity<ApiResponse<CustomerResponse>> getCustomerById(@PathVariable("customer-id") @Positive Long customerId) {
        return response("Customer details retrieved successfully.",customerService.getCustomerById(customerId));
    }

    @DeleteMapping("/{customer-id}")
    @Operation(summary = "Delete order by ID")
    public ResponseEntity<ApiResponse<Object>> deleteCustomerById(@PathVariable("customer-id") @Positive Long customerId) {
        customerService.deleteCustomerById(customerId);
        return responseForDelete("Customer has been deleted successfully.");
    }


}
