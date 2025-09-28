package com.techworm.sgsgs.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

	@Bean
	OpenAPI customOpenAPI() {
		return new OpenAPI().info(new Info().title("Sane Guruji Selu Service API").version("1.0.0")
				.description("API documentation for Sane Guruji Selu domain services"));
	}
}