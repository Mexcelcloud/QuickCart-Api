package com.bricksandcode.quickcart.service;

import com.bricksandcode.quickcart.dto.ProductRequest;
import com.bricksandcode.quickcart.dto.ProductResponse;
import com.bricksandcode.quickcart.exception.ProductNotFoundException;
import com.bricksandcode.quickcart.mapper.ProductMapper;
import com.bricksandcode.quickcart.model.Product;
import com.bricksandcode.quickcart.repository.ProductRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private static final Logger logger =
            LoggerFactory.getLogger(ProductService.class);

    private final ProductRepository repository;
    private final ProductMapper mapper;

    public ProductService(ProductRepository repository,
                          ProductMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<ProductResponse> getAllProducts() {

        logger.info("Retrieving all products.");

        return repository.findAll()
                .stream()
                .map(mapper::toResponse)
                .toList();
    }

    public ProductResponse getProductById(Long id) {

        logger.info("Retrieving product with ID {}", id);

        Product product = repository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Product with ID {} not found.", id);
                    return new ProductNotFoundException(id);
                });

        return mapper.toResponse(product);
    }

    public ProductResponse createProduct(ProductRequest request) {

        logger.info("Creating new product: {}", request.getName());

        Product product = mapper.toEntity(request);

        Product saved = repository.save(product);

        logger.info("Product created successfully with ID {}", saved.getId());

        return mapper.toResponse(saved);
    }

    public ProductResponse updateProduct(Long id, ProductRequest request) {

        logger.info("Updating product with ID {}", id);

        Product existing = repository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Product with ID {} not found.", id);
                    return new ProductNotFoundException(id);
                });

        existing.setName(request.getName());
        existing.setDescription(request.getDescription());
        existing.setPrice(request.getPrice());

        Product updated = repository.save(existing);

        logger.info("Product {} updated successfully.", id);

        return mapper.toResponse(updated);
    }

    public void deleteProduct(Long id) {

        logger.info("Deleting product with ID {}", id);

        Product product = repository.findById(id)
                .orElseThrow(() -> {
                    logger.warn("Product with ID {} not found.", id);
                    return new ProductNotFoundException(id);
                });

        repository.delete(product);

        logger.info("Product {} deleted successfully.", id);
    }
}