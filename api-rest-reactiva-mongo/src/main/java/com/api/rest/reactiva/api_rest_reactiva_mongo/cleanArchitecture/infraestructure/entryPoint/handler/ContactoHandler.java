package com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.infraestructure.entryPoint.handler;

import com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.domain.model.Contacto;
import com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.useCase.ContactoUseCase;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
public class ContactoHandler {

    private final ContactoUseCase useCase;

    public ContactoHandler(ContactoUseCase useCase) {
        this.useCase = useCase;
    }

    public Mono<ServerResponse> findAll(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(useCase.findAll(), Contacto.class);
    }

    public Mono<ServerResponse> findById(ServerRequest request) {
        String id = request.pathVariable("id");
        return useCase.findById(id)
                .flatMap(contacto -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .bodyValue(contacto))
                .switchIfEmpty(ServerResponse.notFound().build());
    }
}

