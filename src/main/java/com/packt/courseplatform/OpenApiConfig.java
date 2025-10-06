package com.packt.courseplatform;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI coursePlatformOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("Student Course Platform API")
                        .description("API for managing courses, instructors, and users")
                        .version("1.0"));
    }
}
