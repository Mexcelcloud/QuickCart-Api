package com.bricksandcode.quickcart.service;

import com.bricksandcode.quickcart.dto.ProductRequest;
import com.bricksandcode.quickcart.dto.ProductResponse;
import com.bricksandcode.quickcart.exception.ProductNotFoundException;
import com.bricksandcode.quickcart.mapper.ProductMapper;
import com.bricksandcode.quickcart.model.Product;
import com.bricksandcode.quickcart.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository, ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    // Retrieve all products
    public List<ProductResponse> getAllProducts() {
        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    // Retrieve one product
    public ProductResponse getProductById(Long id) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        return mapper.toResponse(product);
    }

    // Create a product
    public ProductResponse createProduct(ProductRequest request) {

        Product product = mapper.toEntity(request);

        Product savedProduct = repository.save(product);

        return mapper.toResponse(savedProduct);
    }

    // Update a product
    public ProductResponse updateProduct(Long id, ProductRequest request) {

        Product existingProduct = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        existingProduct.setName(request.getName());
        existingProduct.setDescription(request.getDescription());
        existingProduct.setPrice(request.getPrice());

        Product updatedProduct = repository.save(existingProduct);

        return mapper.toResponse(updatedProduct);
    }

    // Delete a product
    public void deleteProduct(Long id) {

        Product product = repository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        repository.delete(product);
    }
}