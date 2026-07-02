package com.bricksandcode.quickcart.repository;

import com.bricksandcode.quickcart.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository extends JpaRepository<Product, Long> {

}