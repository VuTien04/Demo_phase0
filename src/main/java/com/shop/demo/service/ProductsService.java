package com.shop.demo.service;

import com.shop.demo.domain.Products;
import com.shop.demo.dto.request.CreateProductRequestDTO;
import com.shop.demo.dto.request.UpdateProductRequestDTO;
import com.shop.demo.dto.response.ProductResponse;

import java.util.List;

public interface ProductsService {
    public List<Products> getAll();

    public List<ProductResponse> getByColor(String color);
    public List<ProductResponse> getByName(String name);
    public List<ProductResponse> getByNameAndPrice(String name, Long price);
    public ProductResponse createProduct(CreateProductRequestDTO  createProductRequestDTO);
    public List<ProductResponse> filter(String name, String color, Long fromPrice, Long toPrice );
    public ProductResponse updateProduct(UpdateProductRequestDTO updateProductRequestDTO);
}
