package com.shop.demo.mapper;

import com.shop.demo.domain.Variants;
import com.shop.demo.dto.request.VariantsDTO;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface VariantsMapper {
    Variants toVariants(VariantsDTO variantsDTO);
    List<Variants> toVariantsList(List<VariantsDTO> variantsDTOList);
}
