package com.code.objectmapper.mapper;

import com.code.objectmapper.entity.Product;
import com.code.objectmapper.model.ProductDto;
import com.code.objectmapper.model.ProductDtoResponse;
import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;

@Mapper(componentModel = "spring")
public interface ProductMapper {

    OrderMapper MAPPER = Mappers.getMapper(OrderMapper.class);


    Product toEntity(ProductDto order);
    ProductDto toModel(Product order);
    ProductDtoResponse fromEntity(Product entity);
}
