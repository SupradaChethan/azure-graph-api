package com.example.azuregraphapi.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.info.License;
import io.swagger.v3.oas.models.servers.Server;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.List;

@Configuration
public class OpenApiConfig {

    @Value("${server.servlet.context-path:/}")
    private String contextPath;

    @Bean
    public OpenAPI azureGraphApiOpenAPI() {
        Server server = new Server();
        server.setUrl(contextPath);
        server.setDescription("Azure Graph API Server");

        Contact contact = new Contact();
        contact.setName("Azure Graph API Team");
        contact.setEmail("support@example.com");

        License license = new License()
                .name("MIT License")
                .url("https://opensource.org/licenses/MIT");

        Info info = new Info()
                .title("Azure Graph API - Azure Entra Integration")
                .version("1.0.0")
                .description("REST API for accessing Azure Entra (formerly Azure AD) details including users, groups, and applications using Microsoft Graph API")
                .contact(contact)
                .license(license);

        return new OpenAPI()
                .info(info)
                .servers(List.of(server));
    }
}
