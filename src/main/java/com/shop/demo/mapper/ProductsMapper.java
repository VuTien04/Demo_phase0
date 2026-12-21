package com.shop.demo.mapper;

import com.shop.demo.domain.Products;
import com.shop.demo.dto.request.CreateProductRequestDTO;
import com.shop.demo.dto.response.ProductResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductsMapper {
    ProductResponse toProductResponse(Products product);
    List<ProductResponse> toProductResponseList(List<Products> products);

    @Mapping(target = "variants", ignore = true)
    Products toProduct(CreateProductRequestDTO createProductRequestDTO);
}
