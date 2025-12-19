package com.back.servifacil.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.Contact;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConfig {

    @Bean
    public OpenAPI customOpenAPI() {
        return new OpenAPI()
            .info(new Info()
                .title("API ServiFácil")
                .description("API para gestão de serviços e pedidos (Vitrine/Mural).")
                .contact(new Contact().name("Guilherme Massayuki").email("gmoraes806@gmail.com"))
                .version("1.0.0"));
    }
}