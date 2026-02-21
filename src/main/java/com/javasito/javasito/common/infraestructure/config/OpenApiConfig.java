package com.javasito.javasito.common.infraestructure.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Contact;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.info.License;
import io.swagger.v3.oas.annotations.servers.Server;
import org.springframework.context.annotation.Configuration;


@OpenAPIDefinition(
        info = @Info(
                title = "Spring Web API",
                version = "1.0.0",
                contact = @Contact(
                        name = "Backend Team",
                        email = "migaja@gmail.com",
                        url = "https://www.javasito.com"
                ),
                license = @License(
                        name = "Apache 2.0",
                        url = "http://www.apache.org/licenses/LICENSE-2.0.html"
                )
        ),
        servers = @Server(
                url = "http://localhost:8080",
                description = "Local server"
        )
)
@Configuration
public class OpenApiConfig {

}
