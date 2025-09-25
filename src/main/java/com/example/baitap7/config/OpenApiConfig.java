package com.example.baitap7.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI customOpenAPI() {
		return new OpenAPI().info(new Info().title("Baitap 7 API")
				.description("Swagger 3 (springdoc-openapi) for Category & Product CRUD")
				.version("v1.0").contact(new Contact().name("Student").email("student@example.com")));
	}
}


