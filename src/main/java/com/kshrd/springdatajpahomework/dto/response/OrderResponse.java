package com.kshrd.springdatajpahomework.dto.response;

import com.kshrd.springdatajpahomework.property.Status;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Builder
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderResponse {
    private Long orderId;
    private LocalDateTime orderDate;
    private BigDecimal totalAmount;
    private Status status;
    private CustomerResponse customerResponse;
    private List<ProductResponse> productResponse;

}
