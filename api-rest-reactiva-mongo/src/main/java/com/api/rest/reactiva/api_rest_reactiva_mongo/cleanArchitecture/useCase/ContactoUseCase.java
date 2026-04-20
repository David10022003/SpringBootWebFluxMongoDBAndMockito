package com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.useCase;

import com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.domain.model.Contacto;
import com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.domain.repository.ContactoRepository;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

@Service
public class ContactoUseCase {

    private final ContactoRepository repository; // depende de la interfaz, no de MongoDB

    public ContactoUseCase(ContactoRepository repository) {
        this.repository = repository;
    }

    public Flux<Contacto> findAll() {
        return repository.findAll();
    }

    public Mono<Contacto> findById(String id) {
        return repository.findById(id);
    }

    public Mono<Contacto> save(Contacto contacto) {
        return repository.save(contacto);
    }

    public Mono<Void> delete(Contacto contacto) {
        return repository.delete(contacto);
    }
}
