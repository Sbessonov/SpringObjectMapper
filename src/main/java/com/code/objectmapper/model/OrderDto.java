package com.code.objectmapper.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.util.List;

@Data
public class OrderDto {
    @NotNull
    private Long customerId;
    @NotBlank
    private String shippingAddress;
    @NotEmpty
    private List<ItemDto> items;
}
