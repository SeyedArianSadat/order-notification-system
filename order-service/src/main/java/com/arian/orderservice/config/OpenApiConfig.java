package com.arian.orderservice.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI orderServiceOpenAPI() {

        final String securitySchemeName = "Bearer Authentication";

        return new OpenAPI()

                .info(new Info()

                        .title("Order Notification System API")

                        .version("1.0.0")

                        .description("""
                                Order Notification System built with Spring Boot.

                                Features:
                                - JWT Authentication
                                - Role-Based Authorization (Coming Soon)
                                - Order Management
                                - Kafka Event Publishing
                                - Email Notification
                                - PostgreSQL
                                - Swagger/OpenAPI
                                """)

                        .contact(new Contact()
                                .name("Seyed Arian Sadat")
                                .email("your-email@example.com"))

                        .license(new License()
                                .name("MIT License"))
                )

                .externalDocs(new ExternalDocumentation()
                        .description("Project Documentation"))

                .addSecurityItem(
                        new SecurityRequirement()
                                .addList(securitySchemeName)
                )

                .components(
                        new Components()
                                .addSecuritySchemes(
                                        securitySchemeName,
                                        new SecurityScheme()
                                                .name(securitySchemeName)
                                                .type(SecurityScheme.Type.HTTP)
                                                .scheme("bearer")
                                                .bearerFormat("JWT")
                                )
                );
    }
}