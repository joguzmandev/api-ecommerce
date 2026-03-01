package com.jguzman.mapper;

import com.jguzman.dto.ProductDTO;
import com.jguzman.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductDTO toDto(Product product){
        return ProductDTO.builder()
                .id(product.getId())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getUnitPrice())
                .stock(product.getStock())
                .active(product.getActive())
                .build();
    }

    public Product toEntity(ProductDTO productDTO){
        return Product.builder()
                .id(productDTO.getId())
                .name(productDTO.getName())
                .description(productDTO.getDescription())
                .unitPrice(productDTO.getPrice())
                .stock(productDTO.getStock())
                .active(productDTO.getActive())
                .build();
    }
}
