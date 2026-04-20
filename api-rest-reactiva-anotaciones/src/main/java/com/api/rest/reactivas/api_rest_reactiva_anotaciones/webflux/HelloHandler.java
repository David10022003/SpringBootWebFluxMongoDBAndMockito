package com.api.rest.reactivas.api_rest_reactiva_anotaciones.webflux;

import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.time.Duration;

@Component
public class HelloHandler {

    public Mono<ServerResponse> mostrarMensajeMono(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.TEXT_PLAIN)
                .body(
                        Mono.just("Bienvenidos todos, todos"), String.class
                );
    }

    public Mono<ServerResponse> mostrarMensajeFlux(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.TEXT_EVENT_STREAM)
                .body(
                        Flux.just("Bienvenidos ", "todos ",", ", "todos ")
                                .delayElements(Duration.ofSeconds(1)), String.class
                );
    }


}
