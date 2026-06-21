package com.code.objectmapper.mapper;


import com.code.objectmapper.entity.Order;
import com.code.objectmapper.model.OrderDto;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface OrderMapper {

    OrderMapper MAPPER = Mappers.getMapper(OrderMapper.class);


    Order toEntity(OrderDto order);
    OrderDto toModel(Order order);
}
