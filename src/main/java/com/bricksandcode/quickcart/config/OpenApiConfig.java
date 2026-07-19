package com.bricksandcode.quickcart.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI quickCartOpenAPI() {

        return new OpenAPI()

                .info(new Info()

                        .title("QuickCart API")

                        .description(
                                "A production-oriented Spring Boot REST API demonstrating modern backend engineering and DevOps practices."
                        )

                        .version("v1.2")

                        .contact(new Contact()
                                .name("Dennis Sunday Chimezie")
                                .email("Dennismezie3@gmail.com")
                                .url("https://github.com/mexcelcloud"))

                        .license(new License()
                                .name("MIT License")
                                .url("https://opensource.org/licenses/MIT")));
    }
}