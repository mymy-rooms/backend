package com.escapees.my_room.global.config;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    private static final String SCHEME_NAME = "bearerAuth";
    @Bean
    public OpenAPI openAPI() {
        SecurityScheme scheme = new SecurityScheme()
                .name(SCHEME_NAME)
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT");

        return new OpenAPI()
                .info(new Info().title("My Room API").version("v1"))
                        .components(new Components().addSecuritySchemes(SCHEME_NAME, scheme))
                                .addSecurityItem(new SecurityRequirement().addList(SCHEME_NAME));
    }
}
