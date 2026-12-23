package com.shop.demo.controller;

import com.shop.demo.constant.ApiConstant;
import com.shop.demo.domain.Products;
import com.shop.demo.dto.request.CreateProductRequestDTO;
import com.shop.demo.dto.request.UpdateProductRequestDTO;
import com.shop.demo.dto.response.ProductResponse;
import com.shop.demo.service.ProductsService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping(ApiConstant.Products.BASE_URL)
public class ProductsController {
    private final ProductsService productsService;
    @GetMapping()
    public ResponseEntity<List<Products>> getAll(){
        return  ResponseEntity.ok(productsService.getAll());
    }

    @GetMapping(ApiConstant.Products.GET_BY_COLOR)
    public ResponseEntity<List<ProductResponse>> getByColor(@RequestParam String color){
        return  ResponseEntity.ok(productsService.getByColor(color));
    }

    @GetMapping(ApiConstant.Products.GET_BY_NAME)
    public ResponseEntity<List<ProductResponse>> getByName(@RequestParam String name){
        return  ResponseEntity.ok(productsService.getByName(name));
    }

    @GetMapping(ApiConstant.Products.GET_BY_NAME_AND_PRICE)
    public ResponseEntity<List<ProductResponse>> getByNameAndPrice(
            @RequestParam(name = "name") String name,
            @RequestParam(name = "price") Long price){
        return  ResponseEntity.ok(productsService.getByNameAndPrice(name, price));
    }

    @PostMapping()
    public ResponseEntity<ProductResponse> create(@RequestBody CreateProductRequestDTO requestDTO){
        ProductResponse productResponse = productsService.createProduct(requestDTO);
        return ResponseEntity.ok(productResponse);
    }

    @GetMapping(ApiConstant.Products.FILTER)
    public ResponseEntity<List<ProductResponse>> filter(
            @RequestParam(name = "name", required = false) String name,
            @RequestParam(name = "color", required = false) String color,
            @RequestParam(name = "fromPrice", required = false) Long fromPrice,
            @RequestParam(name = "toPrice", required = false) Long toPrice) {
        return ResponseEntity.ok(productsService.filter(name, color, fromPrice, toPrice));
    }

    @PutMapping()
    public ResponseEntity<ProductResponse> update(@RequestBody UpdateProductRequestDTO requestDTO){
        return ResponseEntity.ok(productsService.updateProduct(requestDTO));
    }
}
