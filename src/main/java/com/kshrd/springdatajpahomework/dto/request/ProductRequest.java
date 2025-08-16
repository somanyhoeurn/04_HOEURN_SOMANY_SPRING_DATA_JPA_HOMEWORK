package com.kshrd.springdatajpahomework.dto.request;

import com.kshrd.springdatajpahomework.model.Product;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductRequest {

    @NotBlank(message = "must not be blank")
    private String name;

    @Positive
    private double unitPrice;

    private String description;

    public Product toEntity() {
        return Product.builder()
                .name(name)
                .unitPrice(unitPrice)
                .description(description)
                .build();
    }

}
