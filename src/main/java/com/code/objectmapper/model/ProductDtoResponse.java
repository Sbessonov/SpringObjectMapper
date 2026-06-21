package com.code.objectmapper.model;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class ProductDtoResponse {
    private Long productId;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer quantityInStock;
}
