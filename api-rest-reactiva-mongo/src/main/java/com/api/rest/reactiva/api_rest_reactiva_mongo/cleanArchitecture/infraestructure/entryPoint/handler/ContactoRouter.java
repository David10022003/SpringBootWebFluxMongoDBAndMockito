package com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.infraestructure.entryPoint.handler;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.GET;

@Configuration
public class ContactoRouter {

    @Bean
    public RouterFunction<ServerResponse> routeContacto(ContactoHandler handler) {
        return RouterFunctions
                .route(GET("/api/v1/contactos"), handler::findAll)
                .andRoute(GET("/api/v1/contactos/{id}"), handler::findById);
    }
}
