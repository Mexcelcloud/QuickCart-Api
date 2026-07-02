package com.bricksandcode.quickcart.config;

import com.bricksandcode.quickcart.model.Product;
import com.bricksandcode.quickcart.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataLoader {

    @Bean
    CommandLineRunner loadData(ProductRepository repository) {

        return args -> {

            if (repository.count() == 0) {

                repository.save(new Product(
                        null,
                        "Gaming Laptop",
                        "16GB RAM, 512GB SSD",
                        1200.00));

                repository.save(new Product(
                        null,
                        "Wireless Mouse",
                        "Bluetooth Mouse",
                        35.99));

                repository.save(new Product(
                        null,
                        "Mechanical Keyboard",
                        "RGB Backlit Keyboard",
                        89.99));
            }

        };
    }
}