package com.shop.demo.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.shop.demo.Enum.Status;
import com.shop.demo.constant.DatabaseConstant;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = DatabaseConstant.Variants.TABLE)
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Variants extends AbstractEntity {
    @Column(name = DatabaseConstant.Variants.NAME)
    private String name;

    @Column(name = DatabaseConstant.Variants.VARIANT_NO)
    private String variantNo;

    @Column(name = DatabaseConstant.Variants.SKU)
    private String sku;

    @Column(name = DatabaseConstant.Variants.PRICE)
    private Double price;

    @Column(name = DatabaseConstant.Variants.DESCRIPTION)
    private String description;

    @Column(name = DatabaseConstant.Variants.IMAGE)
    private String image;

    @Column(name = DatabaseConstant.Variants.VIDEO)
    private String video;

    @Column(name = DatabaseConstant.Variants.STOCK)
    private Long stock;

    @Column(name = DatabaseConstant.Variants.COLOR)
    private String color;

    @Column(name = DatabaseConstant.Variants.IS_DELETED)
    private Boolean is_delete;

    @Column(name = DatabaseConstant.Variants.STATUS)
    private Status status;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "product_id")
    @JsonIgnore
    private Products product;
}
