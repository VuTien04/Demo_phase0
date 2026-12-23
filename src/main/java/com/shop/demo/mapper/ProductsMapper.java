package com.shop.demo.mapper;

import com.shop.demo.domain.Products;
import com.shop.demo.dto.request.CreateProductRequestDTO;
import com.shop.demo.dto.request.UpdateProductRequestDTO;
import com.shop.demo.dto.response.ProductResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;

import java.util.List;

@Mapper(componentModel = "spring")
public interface ProductsMapper {
    ProductResponse toProductResponse(Products product);
    List<ProductResponse> toProductResponseList(List<Products> products);

    @Mapping(target = "variants", ignore = true)
    Products toProduct(CreateProductRequestDTO createProductRequestDTO);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "variants", ignore = true)
    void toProductUpdate(UpdateProductRequestDTO updateProductRequestDTO, @MappingTarget Products product);
}
