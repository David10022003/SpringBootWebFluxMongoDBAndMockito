package com.api.rest.reactiva.api_rest_reactiva_mongo.repository;

import com.api.rest.reactiva.api_rest_reactiva_mongo.documents.Contacto;
import org.springframework.data.mongodb.repository.ReactiveMongoRepository;
import reactor.core.publisher.Mono;

public interface ContactoRepository extends ReactiveMongoRepository<Contacto, String> {

    Mono<Contacto> findFirstByEmail(String email);
    Mono<Contacto> findFirstByTelefonoOrNombre(String telefonoOrNombre);

}
