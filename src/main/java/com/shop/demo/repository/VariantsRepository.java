package com.shop.demo.repository;

import com.shop.demo.domain.Variants;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VariantsRepository extends JpaRepository<Variants, String> {
}
