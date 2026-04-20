package com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.infraestructure.drivenAdapter.mongodb;

import com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.domain.model.Contacto;
import com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.domain.repository.ContactoRepository;
import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Repository
public class ContactoRepositoryImpl implements ContactoRepository {

    private final ContactoMongoRepository mongoRepository;

    public ContactoRepositoryImpl(ContactoMongoRepository mongoRepository) {
        this.mongoRepository = mongoRepository;
    }

    @Override
    public Flux<Contacto> findAll() {
        return mongoRepository.findAll();
    }

    @Override
    public Mono<Contacto> findById(String id) {
        return mongoRepository.findById(id);
    }

    @Override
    public Mono<Contacto> save(Contacto contacto) {
        return mongoRepository.save(contacto);
    }

    @Override
    public Mono<Void> delete(Contacto contacto) {
        return mongoRepository.delete(contacto);
    }
}
