package com.prakash.rest_reference.mapper;

import com.prakash.rest_reference.dto.ProductDtos.ProductResponse;
import com.prakash.rest_reference.entity.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public ProductResponse toResponse(Product product) {
        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getCategory(),
                product.getPrice(),
                product.isInStock(),
                product.getCreatedAt()
        );
    }
}