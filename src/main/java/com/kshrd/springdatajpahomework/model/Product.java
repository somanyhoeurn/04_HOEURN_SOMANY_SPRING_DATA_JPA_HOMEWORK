package com.kshrd.springdatajpahomework.model;

import com.kshrd.springdatajpahomework.dto.response.ProductResponse;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "products")
@Builder
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long id;

    private String name;

    @Column(name = "unit_price")
    private double unitPrice;

    private String description;

    @OneToMany(mappedBy = "product" ,cascade = CascadeType.ALL, orphanRemoval = true)
    private List<OrderItem> orderItems;

    public ProductResponse toResponse() {
        return ProductResponse.builder()
                .productId(id)
                .name(name)
                .unitPrice(unitPrice)
                .description(description)
                .build();
    }

}
