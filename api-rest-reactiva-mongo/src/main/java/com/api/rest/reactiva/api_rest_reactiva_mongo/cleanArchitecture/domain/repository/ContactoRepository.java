package com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.domain.repository;

import com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.domain.model.Contacto;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

public interface ContactoRepository {
    Flux<Contacto> findAll();
    Mono<Contacto> findById(String id);
    Mono<Contacto> save(Contacto contacto);
    Mono<Void> delete(Contacto contacto);
}
