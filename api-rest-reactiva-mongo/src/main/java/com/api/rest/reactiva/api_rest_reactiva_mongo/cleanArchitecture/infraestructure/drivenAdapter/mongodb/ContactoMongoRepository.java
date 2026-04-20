package com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.infraestructure.drivenAdapter.mongodb;

import com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.domain.model.Contacto;
import org.springframework.data.repository.reactive.ReactiveCrudRepository;
import reactor.core.publisher.Mono;

public interface ContactoMongoRepository extends ReactiveCrudRepository<Contacto, String> {

    // Spring genera el query automáticamente por el nombre del método
    Mono<Contacto> findByEmail(String email);
}