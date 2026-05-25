package org.csu.jpetstore.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {
    @Bean
    public OpenAPI jpetstoreOpenAPI() {
        return new OpenAPI()
                .info(new Info()
                        .title("JPetStore Management API")
                        .description("RESTful API for JPetStore backend management system")
                        .version("1.0.0"));
    }
}
