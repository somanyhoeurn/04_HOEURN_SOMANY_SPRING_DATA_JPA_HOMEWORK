package com.kshrd.springdatajpahomework.service.serviceImp;

import com.kshrd.springdatajpahomework.property.CustomerProperty;
import com.kshrd.springdatajpahomework.dto.request.CustomerRequest;
import com.kshrd.springdatajpahomework.dto.response.CustomerResponse;
import com.kshrd.springdatajpahomework.dto.response.PaginatedResponse;
import com.kshrd.springdatajpahomework.dto.response.Pagination;
import com.kshrd.springdatajpahomework.exception.BadRequestException;
import com.kshrd.springdatajpahomework.exception.NotFoundException;
import com.kshrd.springdatajpahomework.model.Customer;
import com.kshrd.springdatajpahomework.model.CustomerAccount;
import com.kshrd.springdatajpahomework.repository.CustomerAccountRepository;
import com.kshrd.springdatajpahomework.repository.CustomerRepository;
import com.kshrd.springdatajpahomework.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomerServiceImp implements CustomerService {

    private final CustomerRepository customerRepository;
    private final CustomerAccountRepository customerAccountRepository;

    @Override
    public CustomerResponse createCustomer(CustomerRequest customerRequest) {
        if (customerAccountRepository.existsByUsername(customerRequest.getUsername())) {
            throw new BadRequestException("Username already exists");
        }
        Customer customer = customerRequest.toEntity();

        if (customer.getAccount() != null) {
            customer.getAccount().setCustomer(customer);
        }
        return customerRepository.save(customer).toResponse();
    }

    @Override
    public PaginatedResponse<CustomerResponse> getAllCustomers(int page, int size, CustomerProperty property, Sort.Direction direction) {
        Page<Customer> customerPage = customerRepository.findAll(PageRequest.of(page - 1, size, Sort.by(direction, property.name().toLowerCase())));
        return PaginatedResponse.<CustomerResponse>builder()
                .items(customerPage.getContent().stream().map(Customer::toResponse).collect(Collectors.toList()))
                .pagination(new Pagination(customerPage))
                .build();
    }

    @Override
    public CustomerResponse updateCustomerById(Long customerId, CustomerRequest customerRequest) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new NotFoundException("Customer not found with id: " + customerId));

        customer.setName(customerRequest.getName());
        customer.setAddress(customerRequest.getAddress());
        customer.setPhoneNumber(customerRequest.getPhoneNumber());

        if (customer.getAccount() == null) {
            customer.setAccount(new CustomerAccount());
            customer.getAccount().setCustomer(customer);
        }

        customer.getAccount().setUsername(customerRequest.getUsername());
        customer.getAccount().setPassword(customerRequest.getPassword());

        return customerRepository.save(customer).toResponse();
    }

    @Override
    public CustomerResponse getCustomerById(Long customerId) {
        Customer customer = customerRepository.findById(customerId).orElseThrow(() -> new NotFoundException("Customer not found with id: " + customerId));
        return customer.toResponse();
    }

    @Override
    public void deleteCustomerById(Long customerId) {
        customerRepository.findById(customerId).orElseThrow(() -> new NotFoundException("Customer not found with id: " + customerId));
        customerRepository.deleteById(customerId);
    }
}
