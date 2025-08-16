package com.kshrd.springdatajpahomework.dto.request;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OrderRequest {

    private Integer quantity;
    private Long productId;

}
