package com.arian.orderservice.config;

import io.swagger.v3.oas.models.ExternalDocumentation;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI orderServiceOpenAPI() {

        return new OpenAPI()

                .info(new Info()

                        .title("Order Notification System API")

                        .description("""
                                Microservice responsible for managing customer orders.
                                
                                Features:
                                - Create Order
                                - Get All Orders
                                - Get Order By Id
                                - Delete Order
                                - Publish Kafka Events
                                """)

                        .version("1.0.0")

                        .contact(new Contact()
                                .name("Seyed Arian Sadat")
                                .email("arian@example.com"))

                        .license(new License()
                                .name("MIT License")))

                .externalDocs(new ExternalDocumentation()
                        .description("Project Documentation"));
    }

}