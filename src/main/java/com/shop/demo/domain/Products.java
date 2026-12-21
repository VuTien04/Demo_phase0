package com.shop.demo.domain;

import com.shop.demo.constant.DatabaseConstant;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder(toBuilder = true)
@Table(name = DatabaseConstant.Product.TABLE)
public class Products extends AbstractEntity {
    @Column(name = DatabaseConstant.Product.NAME)
    private String name;
    @Column(name = DatabaseConstant.Product.PRICE)
    private Long price;
    @Column(name = DatabaseConstant.Product.COLOR)
    private String color;
    @Column(name = DatabaseConstant.Product.DESCRIPTION)
    private String description;

    @OneToMany(mappedBy = "product")
    private List<Variants> variants;
}
