package com.api.rest.reactiva.api_rest_reactiva_mongo.functional;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

import static org.springframework.web.reactive.function.server.RequestPredicates.*;

@Configuration
public class ContactoRouter {

    @Bean
    public RouterFunction<ServerResponse> routeContacto(ContactoHandler handler) {
        return RouterFunctions
                .route(GET("/functional/contactos"), handler::findAllContactos)
                .andRoute(GET("/functional/contactos/{id}"), handler::findContactoById)
                .andRoute(GET("/functional/contactos/byEmail/{email}"), handler::findContactoByEmail)
                .andRoute(POST("/functional/contactos/"), handler::insertContact)
                .andRoute(PUT("/functional/contactos/{id}"), handler::updateContact)
                .andRoute(DELETE("/functional/contactos/{id}"), handler::deleteContact);
    }
}
