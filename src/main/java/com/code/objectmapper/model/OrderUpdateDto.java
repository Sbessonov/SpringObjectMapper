package com.code.objectmapper.model;

import com.code.objectmapper.entity.OrderStatus;
import lombok.Data;

@Data
public class OrderUpdateDto {

    private String shipmentAddress;
    private OrderStatus status;
}
