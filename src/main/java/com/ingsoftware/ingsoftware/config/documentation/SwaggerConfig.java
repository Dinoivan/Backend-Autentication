package com.ingsoftware.ingsoftware.config.documentation;

import io.swagger.v3.oas.models.Components;
import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.security.SecurityRequirement;
import io.swagger.v3.oas.models.security.SecurityScheme;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class SwaggerConfig {

    @Value("${Trabajo.openapi.dev-url}")
    private String devUrl;

    @Bean
    public OpenAPI myOpenAPI() {
        //Definir el servidor de desarrollo
        Server prdserver = new Server();
        prdserver.setUrl(this.devUrl);
        prdserver.setDescription("Server URL in Development Environment");

        //Información de contacto
        Contact contact = new Contact();
        contact.setEmail("dino_pv_15@hotmail.com");
        contact.setName("Dino");
        contact.setUrl("https://github.com/dino/pv-15");

        //Información general de la API
        Info info = new Info()
                .title("Authentication Managment API")
                .version("1.0.0")
                .contact(contact)
                .description("This API exposes endpoints of Task Managment")
                .termsOfService("Terms of Service");

        //Configuración de seguridad con JWT
        SecurityScheme securityScheme = new SecurityScheme()
                .type(SecurityScheme.Type.HTTP)
                .scheme("bearer")
                .bearerFormat("JWT")
                .name("JWT authentication scheme");

        Components components = new Components()
                .addSecuritySchemes("bearerAuth", securityScheme);

        //Requerimiento de securidad para utilizar operaciones
        SecurityRequirement securityRequirement = new SecurityRequirement().addList("bearerAuth");



        return new OpenAPI()
                .info(info)
                .servers(List.of(prdserver))
                .components(components)
                .security(List.of(securityRequirement));
    }
}
