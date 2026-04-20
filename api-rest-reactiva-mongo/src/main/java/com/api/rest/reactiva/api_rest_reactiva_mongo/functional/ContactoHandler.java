package com.api.rest.reactiva.api_rest_reactiva_mongo.functional;

import com.api.rest.reactiva.api_rest_reactiva_mongo.documents.Contacto;
import com.api.rest.reactiva.api_rest_reactiva_mongo.repository.ContactoRepository;
import com.mongodb.internal.connection.Server;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

import static org.springframework.web.reactive.function.BodyInserters.fromValue;

@Component
public class ContactoHandler {

    @Autowired
    ContactoRepository contactoRepository;

    private Mono<ServerResponse> response404 = ServerResponse.notFound().build();
    private Mono<ServerResponse> response406 = ServerResponse.status(HttpStatus.NOT_ACCEPTABLE).build();

    //Listar contactos
    public Mono<ServerResponse> findAllContactos(ServerRequest request) {
        return ServerResponse.ok()
                .contentType(MediaType.APPLICATION_JSON)
                .body(contactoRepository.findAll(), Contacto.class);
    }

    //Listar un contacto
    public Mono<ServerResponse> findContactoById(ServerRequest request) {
        String id = request.pathVariable("id");

        return contactoRepository.findById(id)
                .flatMap(contacto ->
                    ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .body(fromValue(contacto))
                )
                .switchIfEmpty(response404);

    }

    //Listar un contacto por email
    public Mono<ServerResponse> findContactoByEmail(ServerRequest request) {
        String email = request.pathVariable("email");

        return contactoRepository.findFirstByEmail(email)
                .flatMap(contacto ->
                        ServerResponse.ok()
                                .contentType(MediaType.APPLICATION_JSON)
                                .body(fromValue(contacto))
                )
                .switchIfEmpty(response404);

    }

    //Insertar un contacto
    public Mono<ServerResponse> insertContact(ServerRequest request) {
        Mono<Contacto> contactoMono = request.bodyToMono(Contacto.class);

        return contactoMono
                .flatMap(contacto -> contactoRepository.save(contacto)
                    .flatMap(contactoGuardado -> ServerResponse.ok()
                            .contentType(MediaType.APPLICATION_JSON)
                            .body(fromValue(contactoGuardado))))
                .switchIfEmpty(response406);
    }

    //Actualizar un contacto
    public Mono<ServerResponse> updateContact(ServerRequest request) {
        Mono<Contacto> contacto = request.bodyToMono(Contacto.class);
        String id = request.pathVariable("id");

        return contacto
                .flatMap(contactoActualizar -> contactoRepository.findById(id)
                    .flatMap(oldContacto -> {
                        contactoActualizar.setId(oldContacto.getId());
                        return contactoRepository.save(contactoActualizar);
                    })
                    .flatMap(contactoActualizado -> ServerResponse.ok()
                    .contentType(MediaType.APPLICATION_JSON)
                            .body(fromValue(contactoActualizado)))
                    .switchIfEmpty(response404)
                );

    }

    //Eliminar contacto
    public Mono<ServerResponse> deleteContact(ServerRequest request) {
        String id = request.pathVariable("id");

        return contactoRepository.findById(id)
                .flatMap(contacto -> contactoRepository.delete(contacto)
                        .then(ServerResponse.ok()
                                .contentType(MediaType.APPLICATION_JSON)
                                .body(fromValue(contacto))
                        )
                )
                .switchIfEmpty(response404);
                /*contactoRepository.deleteById(id)
                .flatMap(contactoEliminado -> ServerResponse.ok()
                        .contentType(MediaType.APPLICATION_JSON)
                        .body(contactoEliminado, Void.class)
                );*/
    }


}
