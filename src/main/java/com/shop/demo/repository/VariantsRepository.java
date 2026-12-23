package com.shop.demo.repository;

import com.shop.demo.domain.Variants;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface VariantsRepository extends JpaRepository<Variants, String> {
    @Modifying
    @Query(value = """
           UPDATE variants v
           SET v.is_deleted = true
           WHERE v.id IN :variantIds
    """,nativeQuery = true
    )
    void softDeleteVariantsByIds(List<String> variantIds);
}
