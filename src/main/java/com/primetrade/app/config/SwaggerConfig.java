package com.primetrade.app.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeIn;
import io.swagger.v3.oas.annotations.enums.SecuritySchemeType;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.security.SecurityScheme;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
        info = @Info(
                title = "Primetrade.ai Task Manager API",
                version = "v1",
                description = "REST API with JWT Auth, RBAC, and Task CRUD",
                contact = @Contact(name = "Primetrade Backend Intern")
        ),
        servers = {
                @Server(url = "http://localhost:8080", description = "Local Dev Server")
        }
)
@SecurityScheme(
        name = "bearerAuth",
        description = "JWT Bearer Token",
        scheme = "bearer",
        type = SecuritySchemeType.HTTP,
        bearerFormat = "JWT",
        in = SecuritySchemeIn.HEADER
)
public class SwaggerConfig {
    // springdoc-openapi auto-configures everything
    // Visit: http://localhost:8080/swagger-ui.html
}