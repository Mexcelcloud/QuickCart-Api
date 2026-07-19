package com.bricksandcode.quickcart.service;

import com.bricksandcode.quickcart.dto.ProductRequest;
import com.bricksandcode.quickcart.dto.ProductResponse;
import com.bricksandcode.quickcart.exception.ProductNotFoundException;
import com.bricksandcode.quickcart.mapper.ProductMapper;
import com.bricksandcode.quickcart.model.Product;
import com.bricksandcode.quickcart.repository.ProductRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

@ExtendWith(MockitoExtension.class)
class ProductServiceTest {

    @Mock
    private ProductRepository repository;

    @Mock
    private ProductMapper mapper;

    @InjectMocks
    private ProductService service;

    @Test
    void shouldReturnAllProducts() {

        Product product = new Product();
        product.setId(1L);
        product.setName("Gaming Laptop");
        product.setDescription("16GB RAM");
        product.setPrice(1200.00);

        ProductResponse response = new ProductResponse(
                1L,
                "Gaming Laptop",
                "16GB RAM",
                1200.00
        );

        when(repository.findAll()).thenReturn(List.of(product));
        when(mapper.toResponse(product)).thenReturn(response);

        List<ProductResponse> products = service.getAllProducts();

        assertEquals(1, products.size());
        assertEquals("Gaming Laptop", products.get(0).getName());

        verify(repository, times(1)).findAll();
    }

    @Test
    void shouldReturnProductById() {

        Product product = new Product();
        product.setId(1L);
        product.setName("Gaming Laptop");
        product.setDescription("16GB RAM");
        product.setPrice(1200.00);

        ProductResponse response = new ProductResponse(
                1L,
                "Gaming Laptop",
                "16GB RAM",
                1200.00
        );

        when(repository.findById(1L)).thenReturn(Optional.of(product));
        when(mapper.toResponse(product)).thenReturn(response);

        ProductResponse result = service.getProductById(1L);

        assertEquals("Gaming Laptop", result.getName());

        verify(repository).findById(1L);
    }

    @Test
    void shouldThrowExceptionWhenProductNotFound() {

        when(repository.findById(99L))
                .thenReturn(Optional.empty());

        assertThrows(
                ProductNotFoundException.class,
                () -> service.getProductById(99L)
        );
    }

    @Test
    void shouldCreateProduct() {

        ProductRequest request = new ProductRequest(
                "Gaming Laptop",
                "16GB RAM",
                1200.00
        );

        Product product = new Product();
        product.setId(1L);
        product.setName("Gaming Laptop");
        product.setDescription("16GB RAM");
        product.setPrice(1200.00);

        ProductResponse response = new ProductResponse(
                1L,
                "Gaming Laptop",
                "16GB RAM",
                1200.00
        );

        when(mapper.toEntity(request)).thenReturn(product);
        when(repository.save(product)).thenReturn(product);
        when(mapper.toResponse(product)).thenReturn(response);

        ProductResponse created = service.createProduct(request);

        assertEquals(1L, created.getId());

        verify(repository).save(product);
    }
}