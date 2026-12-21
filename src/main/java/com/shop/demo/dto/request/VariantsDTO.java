package com.shop.demo.dto.request;

import com.shop.demo.Enum.Status;
import com.shop.demo.constant.DatabaseConstant;
import jakarta.persistence.Column;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VariantsDTO {
    private String name;
    private String variantNo;
    private String sku;
    private Double price;
    private String description;
    private String image;
    private String video;
    private Long stock;
    private String color;
    private Boolean is_delete;
    private Status status;
}
