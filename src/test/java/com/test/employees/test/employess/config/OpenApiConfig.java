package com.test.employees.test.employess.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI employeeOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("Employee Management API")
                        .description("REST API for employee management, including creation, retrieval, updating, searching, and deletion of employees.")
                        .version("1.0.0"));
    }
}
