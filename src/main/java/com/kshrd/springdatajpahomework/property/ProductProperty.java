package com.kshrd.springdatajpahomework.property;

import lombok.Getter;

@Getter
public enum ProductProperty {

    ID("id"),
    NAME("name"),
    UNIT_PRICE("unitPrice");

    private final String field;

    ProductProperty(String field) {
        this.field = field;
    }

}
