package com.bricksandcode.quickcart.controller;

import com.bricksandcode.quickcart.dto.ProductRequest;
import com.bricksandcode.quickcart.dto.ProductResponse;
import com.bricksandcode.quickcart.service.ProductService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@Tag(
        name = "Product Management",
        description = "Endpoints for creating, retrieving, updating and deleting products."
)
public class ProductController {

    private final ProductService service;

    public ProductController(ProductService service) {
        this.service = service;
    }

    @Operation(
            summary = "Retrieve all products",
            description = "Returns a list of all available products."
    )
    @GetMapping
    public ResponseEntity<List<ProductResponse>> getAllProducts() {
        return ResponseEntity.ok(service.getAllProducts());
    }

    @Operation(
            summary = "Retrieve a product by ID",
            description = "Returns a single product matching the supplied ID."
    )
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProductById(
            @Parameter(description = "Unique identifier of the product")
            @PathVariable Long id) {

        return ResponseEntity.ok(service.getProductById(id));
    }

    @Operation(
            summary = "Create a new product",
            description = "Creates a new product and returns the created resource."
    )
    @PostMapping
    public ResponseEntity<ProductResponse> createProduct(
            @Valid @RequestBody ProductRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.createProduct(request));
    }

    @Operation(
            summary = "Update an existing product",
            description = "Updates the details of an existing product."
    )
    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(
            @Parameter(description = "Unique identifier of the product")
            @PathVariable Long id,
            @Valid @RequestBody ProductRequest request) {

        return ResponseEntity.ok(service.updateProduct(id, request));
    }

    @Operation(
            summary = "Delete a product",
            description = "Deletes the specified product."
    )
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteProduct(
            @Parameter(description = "Unique identifier of the product")
            @PathVariable Long id) {

        service.deleteProduct(id);
    }
}