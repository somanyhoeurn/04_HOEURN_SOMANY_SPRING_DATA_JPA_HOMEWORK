package com.kshrd.springdatajpahomework.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Homework Spring Data JPA")
                        .version("1.0")
                        .description("This API provides endpoints for managing customers, products, orders using Spring Data JPA.")
                );
    }
}
