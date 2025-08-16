package com.kshrd.springdatajpahomework.controller;

import com.kshrd.springdatajpahomework.property.OrderProperty;
import com.kshrd.springdatajpahomework.property.Status;
import com.kshrd.springdatajpahomework.base.BaseController;
import com.kshrd.springdatajpahomework.dto.request.OrderRequest;
import com.kshrd.springdatajpahomework.dto.response.ApiResponse;
import com.kshrd.springdatajpahomework.dto.response.OrderResponse;
import com.kshrd.springdatajpahomework.dto.response.PaginatedResponse;
import com.kshrd.springdatajpahomework.service.OrderService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Positive;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
@Tag(name = "Order")
public class OrderController extends BaseController {

    private final OrderService orderService;

    @PostMapping("/customers/{customer-id}")
    @Operation(summary = "Create order(s) for a customer")
    public ResponseEntity<ApiResponse<OrderResponse>> createOrderByCustomerId(@PathVariable("customer-id") @Positive Long customerId,
                                                                              @RequestBody @Valid List<OrderRequest> orderRequest) {
        return createResponse("Order has been created successfully.", HttpStatus.CREATED,orderService.createOrderByCustomerId(customerId,orderRequest));
    }

    @GetMapping("/{order-id}")
    @Operation(summary = "Get order details by ID")
    public ResponseEntity<ApiResponse<OrderResponse>> getOrderByOrderId(@PathVariable("order-id") @Positive Long orderId) {
        return response("Order details retrieved successfully.",orderService.getOrderOrderId(orderId));
    }

    @PutMapping("/{order-id}/status")
    @Operation(summary = "Update order status")
    public ResponseEntity<ApiResponse<OrderResponse>> updateOrderStatus(@PathVariable("order-id") Long orderId, Status status){
        return response("Order status has been updated successfully.",orderService.updateOrderStatus(orderId,status));
    }

    @GetMapping("/customers/{customer-id}")
    @Operation(summary = "List orders by customer (paginated)")
    public ResponseEntity<ApiResponse<PaginatedResponse<OrderResponse>>> getAllOrderByCustomerId(@PathVariable("customer-id") @Positive Long customerId,
                                                                                  @RequestParam(defaultValue = "1") int page,
                                                                                  @RequestParam(defaultValue = "10") int size,
                                                                                  OrderProperty orderProperty,
                                                                                  Sort.Direction direction) {
        return response("Order list by customer retrieved successfully.",orderService.getAllOrderByCustomerId(customerId,page,size, orderProperty,direction));
    }

    @DeleteMapping("/{order-id}")
    @Operation(summary = "Delete customer by ID")
    public ResponseEntity<ApiResponse<Object>> deleteOrderById(@PathVariable("order-id") @Positive Long orderId) {
        orderService.deleteOrderById(orderId);
        return responseForDelete("This order has been deleted successfully.");
    }

}
