package com.shop.demo.service.impl;

import com.shop.demo.domain.Products;
import com.shop.demo.domain.Variants;
import com.shop.demo.dto.request.CreateProductRequestDTO;
import com.shop.demo.dto.request.UpdateProductRequestDTO;
import com.shop.demo.dto.request.VariantsDTO;
import com.shop.demo.dto.response.ProductResponse;
import com.shop.demo.mapper.ProductsMapper;
import com.shop.demo.mapper.VariantsMapper;
import com.shop.demo.repository.ProductsRepository;
import com.shop.demo.repository.VariantsRepository;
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
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductsServiceImpl implements ProductsService {
    private final ProductsRepository productsRepository;
    private final VariantsRepository variantsRepository;
    private final ProductsMapper productsMapper;
    private final VariantsMapper variantsMapper;
    private final EntityManager entityManager;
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
        validateProduct(requestDto);
        if(!(requestDto.getVariants() == null)){
            validateVariant(requestDto.getVariants());
        }
        Products products = productsMapper.toProduct(requestDto);
        List<Variants> variants = variantsMapper.toVariantsList(requestDto.getVariants());
        Products productSave =  productsRepository.save(products);
        if (variants != null && !variants.isEmpty()){
            variants.forEach(item->item.setProduct(productSave));
            List<Variants> variantSaved = variantsRepository.saveAll(variants);
            productSave.setVariants(variantSaved);
        }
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
            predicates.add(predicate);
        }
        if (!BaseUtils.isEmpty(color)){
            Predicate predicate = criteriaBuilder.like(root.get("color"),"%"+color+"%");
            predicates.add(predicate);
        }
        if(fromPrice!=null && fromPrice >=0 ){
            Predicate predicate = criteriaBuilder.greaterThanOrEqualTo(root.get("price"), fromPrice);
            predicates.add(predicate);
        }
        if(toPrice!=null && toPrice >=0 ){
            Predicate predicate = criteriaBuilder.lessThanOrEqualTo(root.get("price"), toPrice);
            predicates.add(predicate);
        }
        criteriaQuery.where(predicates.toArray(new Predicate[0]));
        List<Products> products = entityManager.createQuery(criteriaQuery).getResultList();

        return productsMapper.toProductResponseList(products);
    }

    @Override
    @Transactional(rollbackFor = Exception.class)
    public ProductResponse updateProduct(UpdateProductRequestDTO updateProductRequestDTO) {
        validateUpdateProduct(updateProductRequestDTO);
        validateVariant(updateProductRequestDTO.getVariants());
        Products products = productsRepository.findById(updateProductRequestDTO.getId()).
                orElseThrow(()->new RuntimeException("product not found"));
        List<Variants> variantsList = products.getVariants();
        productsMapper.toProductUpdate(updateProductRequestDTO, products);
        if (variantsList != null){
            List<Variants> variantsSaved =  updateVariantsList(updateProductRequestDTO.getVariants(),variantsList);
            products.setVariants(variantsSaved);
        }
        return productsMapper.toProductResponse(products);
    }

    public void validateProduct(CreateProductRequestDTO requestDto) {
        if(BaseUtils.isEmpty(requestDto.getName())) {
            throw new IllegalArgumentException("name can't be empty");
        }
        if(BaseUtils.isEmpty(requestDto.getColor())) {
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
            if(BaseUtils.isEmpty(variantsDTO.getName())) {
                throw new IllegalArgumentException("name can't be empty");
            }
            if(BaseUtils.isEmpty(variantsDTO.getColor())) {
                throw new IllegalArgumentException("color can't be empty");
            }
            if(BaseUtils.isEmpty(variantsDTO.getSku())){
                throw new IllegalArgumentException("sku can't be empty");
            }
            if(variantsDTO.getPrice() <= 0) {
                throw new IllegalArgumentException("price can't be negative");
            }
            if (variantsDTO.getStock() <= 0) {
                throw new IllegalArgumentException("stock can't be negative");
            }
        }
    }

    public void validateUpdateProduct(UpdateProductRequestDTO requestDto) {
        if(BaseUtils.isEmpty(requestDto.getName())) {
            throw new IllegalArgumentException("name can't be empty");
        }
        if(BaseUtils.isEmpty(requestDto.getColor())) {
            throw new IllegalArgumentException("color can't be empty");
        }
        if(requestDto.getPrice() == null) {
            throw new IllegalArgumentException("price can't be null");
        }
        if (requestDto.getPrice() <= 0) {
            throw new IllegalArgumentException("price can't be negative");
        }
    }

    public List<Variants> updateVariantsList(List<VariantsDTO> requestDto, List<Variants> variants){
        List<String> variantRequestIds = requestDto.stream().map(VariantsDTO::getId).toList();
        List<String> variantsIds = variants.stream().map(Variants::getId).toList();
        List<Variants> variantsList = new ArrayList<>();
        handleDeleteProduct(variantRequestIds, variantsIds);
        return updateVariants(requestDto, variantsList);
    }

    public void handleDeleteProduct(List<String> variantIds, List<String> variantRequestIds){
        List<String> listDeleteIds = variantIds.stream().filter(i->!variantRequestIds.contains(i)).toList();
        variantsRepository.softDeleteVariantsByIds(listDeleteIds);
    }

    public List<Variants> updateVariants(List<VariantsDTO> requestDto, List<Variants> variants){
        List<Variants> variantsList = new ArrayList<>();
        Map<String,Variants> variantsMap = variants.stream().collect(Collectors.toMap(Variants::getId, Function.identity()));
        for (VariantsDTO variantsDTO : requestDto) {
            if(variantsDTO.getId() == null){
                Variants createVariant = variantsMapper.toVariants(variantsDTO);
                variantsList.add(createVariant);
            }
            if(variantsDTO.getId() != null){
                Variants updateVariant = variantsMap.get(variantsDTO.getId());
                if(updateVariant == null){
                    throw new RuntimeException("variant not found");
                }
                updateVariant = variantsMapper.toVariants(variantsDTO);
                variantsList.add(updateVariant);
            }
        }
        return variantsRepository.saveAll(variantsList);
    }
}
