package com.kshrd.springdatajpahomework.service;

import com.kshrd.springdatajpahomework.property.CustomerProperty;
import com.kshrd.springdatajpahomework.dto.request.CustomerRequest;
import com.kshrd.springdatajpahomework.dto.response.CustomerResponse;
import com.kshrd.springdatajpahomework.dto.response.PaginatedResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.data.domain.Sort;

public interface CustomerService {
    CustomerResponse createCustomer(CustomerRequest customerRequest);

    PaginatedResponse<CustomerResponse> getAllCustomers(int page, int size, CustomerProperty property, Sort.Direction direction);

    CustomerResponse updateCustomerById(@Positive Long customerId, @Valid CustomerRequest customerRequest);

    CustomerResponse getCustomerById(@Positive Long customerId);

    void deleteCustomerById(@Positive Long customerId);

}
