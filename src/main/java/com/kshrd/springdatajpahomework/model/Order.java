package com.kshrd.springdatajpahomework.model;

import com.kshrd.springdatajpahomework.property.Status;
import com.kshrd.springdatajpahomework.dto.response.OrderResponse;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "orders")
@Builder
public class Order {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "order_id")
    private Long id;

    @Column(name = "order_date")
    private LocalDateTime orderDate;

    @Column(name = "total_amount")
    private BigDecimal totalAmount;

    private Status status;

    @ManyToOne
    @JoinColumn(name = "customer_id")
    private Customer customer;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItem;

    public OrderResponse toResponse() {
        return OrderResponse.builder()
                .orderId(id)
                .orderDate(orderDate)
                .totalAmount(totalAmount)
                .status(status)
                .customerResponse(customer.toResponse())
                .productResponse(orderItem.stream()
                        .map(orderItem -> orderItem.getProduct().toResponse())
                        .collect(Collectors.toList()))
                .build();
    }

}
