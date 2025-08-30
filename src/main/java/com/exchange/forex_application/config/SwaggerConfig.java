package com.exchange.forex_application.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class SwaggerConfig {
    
    @Bean
    public OpenAPI customOpenAPI() {
        // Create Info object first
        Info info = new Info();
        info.title("Forex API");
        info.version("1.0.0");
        info.description("API for currency exchange operations");
        
        // Create OpenAPI object
        OpenAPI openAPI = new OpenAPI();
        openAPI.info(info);
        
        return openAPI;
    }
}