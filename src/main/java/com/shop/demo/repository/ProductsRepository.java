package com.shop.demo.repository;

import com.shop.demo.domain.Products;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductsRepository extends JpaRepository<Products,String> {
    List<Products> findByColor(String color);
    List<Products> findByName(String name);
    List<Products> findByNameAndPrice(String name, Long price);
}
