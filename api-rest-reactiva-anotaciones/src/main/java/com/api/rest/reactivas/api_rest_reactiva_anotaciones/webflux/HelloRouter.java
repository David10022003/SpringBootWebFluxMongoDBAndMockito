package com.api.rest.reactivas.api_rest_reactiva_anotaciones.webflux;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;

@Configuration
public class HelloRouter {

    private final HelloHandler helloHandler;

    public HelloRouter(HelloHandler helloHandler) {
        this.helloHandler = helloHandler;
    }

    @Bean
    public RouterFunction<ServerResponse> functionalRoutes(HelloHandler handler) {
        return RouterFunctions
                .route(RequestPredicates.GET("/functional/mono"), helloHandler::mostrarMensajeMono)
                .andRoute(RequestPredicates.GET("/functional/flux"), helloHandler::mostrarMensajeFlux);
    }

}
