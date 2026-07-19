package com.bricksandcode.quickcart.controller;

import com.bricksandcode.quickcart.dto.ProductResponse;
import com.bricksandcode.quickcart.service.ProductService;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(ProductController.class)
class ProductControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private ProductService service;

    @Test
    void shouldReturnAllProducts() throws Exception {

        ProductResponse response = new ProductResponse(
                1L,
                "Gaming Laptop",
                "16GB RAM",
                1200.00
        );

        when(service.getAllProducts())
                .thenReturn(List.of(response));

        mockMvc.perform(get("/products")
                        .contentType(MediaType.APPLICATION_JSON))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$[0].name").value("Gaming Laptop"))
                .andExpect(jsonPath("$[0].price").value(1200.00));
    }
}