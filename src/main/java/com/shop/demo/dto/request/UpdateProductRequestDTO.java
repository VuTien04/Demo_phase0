package com.shop.demo.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class UpdateProductRequestDTO {
    private String id;
    private String name;
    private Long price;
    private String color;
    private String description;
    private List<VariantsDTO> variants;
}
