package com.kshrd.springdatajpahomework.service.serviceImp;

import com.kshrd.springdatajpahomework.property.OrderProperty;
import com.kshrd.springdatajpahomework.property.Status;
import com.kshrd.springdatajpahomework.dto.request.OrderRequest;
import com.kshrd.springdatajpahomework.dto.response.OrderResponse;
import com.kshrd.springdatajpahomework.dto.response.PaginatedResponse;
import com.kshrd.springdatajpahomework.dto.response.Pagination;
import com.kshrd.springdatajpahomework.exception.NotFoundException;
import com.kshrd.springdatajpahomework.model.*;
import com.kshrd.springdatajpahomework.repository.CustomerRepository;
import com.kshrd.springdatajpahomework.repository.OrderRepository;
import com.kshrd.springdatajpahomework.repository.ProductRepository;
import com.kshrd.springdatajpahomework.service.OrderService;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class OrderServiceImp implements OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductRepository productRepository;

    @Transactional
    @Override
    public OrderResponse createOrderByCustomerId(Long customerId, List<OrderRequest> orderRequest) {
        Customer customer = customerRepository.findById(customerId)
                .orElseThrow(() -> new NotFoundException("Customer not found with id: " + customerId));

        Order order = Order.builder()
                .customer(customer)
                .status(Status.PENDING)
                .orderDate(LocalDateTime.now())
                .build();

        Order savedOrder = orderRepository.save(order);

        Map<Long, Integer> productQuantityMap = new HashMap<>();

        for (OrderRequest req : orderRequest) {
            productQuantityMap.merge(req.getProductId(), req.getQuantity(), Integer::sum);
        }

        List<OrderItem> orderItems = new ArrayList<>();

        for (Map.Entry<Long, Integer> entry : productQuantityMap.entrySet()) {
            Product product = productRepository.findById(entry.getKey())
                    .orElseThrow(() -> new NotFoundException("Product not found with id: " + entry.getKey()));

            OrderItem orderItem = new OrderItem();
            orderItem.setOrder(savedOrder);
            orderItem.setProduct(product);
            orderItem.setQuantity(entry.getValue());
            orderItem.setId(new OrderItemId(savedOrder.getId(), product.getId()));

            orderItems.add(orderItem);
        }

        savedOrder.setOrderItem(orderItems);

        BigDecimal totalAmount = orderItems.stream()
                .map(item -> BigDecimal.valueOf(item.getProduct().getUnitPrice())
                        .multiply(BigDecimal.valueOf(item.getQuantity())))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        savedOrder.setTotalAmount(totalAmount);

        return orderRepository.save(savedOrder).toResponse();

    }

    @Override
    public OrderResponse getOrderOrderId(Long orderId) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new NotFoundException("Order not found with id: " + orderId));
        return order.toResponse();
    }

    @Override
    public OrderResponse updateOrderStatus(Long orderId, Status status) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new NotFoundException("Order not found with id: " + orderId));
        order.setStatus(status);
        return orderRepository.save(order).toResponse();
    }

    @Override
    public PaginatedResponse<OrderResponse> getAllOrderByCustomerId(Long customerId, int page, int size, OrderProperty orderProperty, Sort.Direction direction) {
        customerRepository.findById(customerId)
                .orElseThrow(() -> new NotFoundException("Customer not found with id: " + customerId));

        Page<Order> orderPage = orderRepository.findByCustomerId(
                customerId,
                PageRequest.of(page-1, size, Sort.by(direction, orderProperty.getField()))
        );

        return PaginatedResponse.<OrderResponse>builder()
                .items(orderPage.getContent().stream()
                        .map(Order::toResponse)
                        .collect(Collectors.toList()))
                .pagination(new Pagination(orderPage))
                .build();
    }

    @Override
    public void deleteOrderById(Long orderId) {
        orderRepository.findById(orderId).orElseThrow(() -> new NotFoundException("Order not found with id: " + orderId));
        orderRepository.deleteById(orderId);
    }
}
