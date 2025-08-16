package com.kshrd.springdatajpahomework.property;

import lombok.Getter;

@Getter
public enum OrderProperty {
    ID("id"),
    ORDER_DATE("orderDate"),
    TOTAL_AMOUNT("totalAmount");

    private final String field;

    OrderProperty(String field) {
        this.field = field;
    }

}
