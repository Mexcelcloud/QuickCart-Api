package com.bricksandcode.quickcart.mapper;

import com.bricksandcode.quickcart.dto.ProductRequest;
import com.bricksandcode.quickcart.dto.ProductResponse;
import com.bricksandcode.quickcart.model.Product;
import org.springframework.stereotype.Component;

@Component
public class ProductMapper {

    public Product toEntity(ProductRequest request) {

        Product product = new Product();

        product.setName(request.getName());
        product.setDescription(request.getDescription());
        product.setPrice(request.getPrice());

        return product;
    }

    public ProductResponse toResponse(Product product) {

        return new ProductResponse(
                product.getId(),
                product.getName(),
                product.getDescription(),
                product.getPrice()
        );
    }
}