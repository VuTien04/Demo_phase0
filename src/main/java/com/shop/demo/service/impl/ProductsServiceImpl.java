package com.shop.demo.service.impl;

import com.shop.demo.domain.Products;
import com.shop.demo.domain.Variants;
import com.shop.demo.dto.request.CreateProductRequestDTO;
import com.shop.demo.dto.request.VariantsDTO;
import com.shop.demo.dto.response.ProductResponse;
import com.shop.demo.mapper.ProductsMapper;
import com.shop.demo.mapper.VariantsMapper;
import com.shop.demo.repository.ProductsRepository;
import com.shop.demo.service.ProductsService;
import com.shop.demo.utils.BaseUtils;
import jakarta.persistence.EntityManager;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductsServiceImpl implements ProductsService {
    private final ProductsRepository productsRepository;
    private final ProductsMapper productsMapper;
    private final VariantsMapper variantsMapper;
    private final EntityManager entityManager;
    private final BaseUtils baseUtils = new BaseUtils();
    @Override
    public List<Products> getAll() {
        return productsRepository.findAll();
    }

    @Override
    public List<ProductResponse> getByColor(String color) {
        if (color == null) {
            throw new IllegalArgumentException("color can't be null");
        }
        return productsMapper.toProductResponseList(productsRepository.findByColor(color));
    }

    @Override
    public List<ProductResponse> getByName(String name) {
        if (name == null) {
            throw new IllegalArgumentException("name can't be null");
        }
        return productsMapper.toProductResponseList(productsRepository.findByName(name));
    }

    @Override
    public List<ProductResponse> getByNameAndPrice(String name, Long price) {
        return List.of();
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProductResponse createProduct(CreateProductRequestDTO requestDto) {
        validateCreateProduct(requestDto);
        if(!(requestDto.getVariants() == null)){
            validateVariant(requestDto.getVariants());
        }
        Products products = productsMapper.toProduct(requestDto);
        List<Variants> variants = variantsMapper.toVariantsList(requestDto.getVariants());
        products.setVariants(variants);
        Products productSave =  productsRepository.save(products);
        return productsMapper.toProductResponse(productSave);
    }

    @Override
    public List<ProductResponse> filter(String name, String color, Long fromPrice, Long toPrice) {
        CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
        CriteriaQuery<Products> criteriaQuery = criteriaBuilder.createQuery(Products.class);
        Root<Products> root = criteriaQuery.from(Products.class);
        List<Predicate> predicates = new ArrayList<>();
        if (name!=null && !name.isEmpty()){
            Predicate predicate = criteriaBuilder.like(root.get("name"), "%"+name+"%");
        }
        criteriaQuery.where(predicates.toArray(new Predicate[0]));
        List<Products> products = entityManager.createQuery(criteriaQuery).getResultList();

        return productsMapper.toProductResponseList(products);
    }

    public void validateCreateProduct(CreateProductRequestDTO requestDto) {
        if(baseUtils.isEmpty(requestDto.getName())) {
            throw new IllegalArgumentException("name can't be empty");
        }
        if(baseUtils.isEmpty(requestDto.getColor())) {
            throw new IllegalArgumentException("color can't be empty");
        }
        if(requestDto.getPrice() == null) {
            throw new IllegalArgumentException("price can't be null");
        }
        if (requestDto.getPrice() <= 0) {
            throw new IllegalArgumentException("price can't be negative");
        }
    }

    public void validateVariant(List<VariantsDTO> dto){
        for (VariantsDTO variantsDTO : dto) {
            if(baseUtils.isEmpty(variantsDTO.getName()) ||  baseUtils.isEmpty(variantsDTO.getColor()) || baseUtils.isEmpty(variantsDTO.getSku())) {
                throw new IllegalArgumentException("name can't be empty");
            }
            if(variantsDTO.getPrice() <= 0) {
                throw new IllegalArgumentException("price can't be negative");
            }
            if (variantsDTO.getStock() <= 0) {
                throw new IllegalArgumentException("stock can't be negative");
            }
        }
    }
}
