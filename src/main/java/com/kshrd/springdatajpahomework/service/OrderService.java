package com.kshrd.springdatajpahomework.service;

import com.kshrd.springdatajpahomework.property.OrderProperty;
import com.kshrd.springdatajpahomework.property.Status;
import com.kshrd.springdatajpahomework.dto.request.OrderRequest;
import com.kshrd.springdatajpahomework.dto.response.OrderResponse;
import com.kshrd.springdatajpahomework.dto.response.PaginatedResponse;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import org.springframework.data.domain.Sort;

import java.util.List;

public interface OrderService {
    OrderResponse createOrderByCustomerId(@Positive Long customerId, @Valid List<OrderRequest> orderRequest);

    OrderResponse getOrderOrderId(@Positive Long orderId);

    OrderResponse updateOrderStatus(Long orderId, Status status);

    PaginatedResponse<OrderResponse> getAllOrderByCustomerId(@Positive Long customerId, int page, int size, OrderProperty orderProperty, Sort.Direction direction);

    void deleteOrderById(@Positive Long orderId);
}
