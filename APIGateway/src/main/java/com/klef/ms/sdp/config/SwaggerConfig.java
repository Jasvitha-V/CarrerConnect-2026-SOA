package com.klef.ms.sdp.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import io.swagger.v3.oas.models.servers.Server;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI careerLinkOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("CareerLink API Gateway")
                        .version("1.0.0")
                        .description("Central Swagger documentation for CareerLink microservices"))
                .addServersItem(new Server()
                        .url("http://localhost:9000/job")
                        .description("Job Service"))
                .addServersItem(new Server()
                        .url("http://localhost:9000/profile")
                        .description("Profile Service"))
                .addServersItem(new Server()
                        .url("http://localhost:9000/application")
                        .description("Application Service"));
    }
}
