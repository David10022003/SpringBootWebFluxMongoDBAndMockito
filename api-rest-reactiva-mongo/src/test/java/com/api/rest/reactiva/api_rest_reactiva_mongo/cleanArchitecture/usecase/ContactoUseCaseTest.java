package com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.usecase;

import com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.domain.model.Contacto;
import com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.domain.repository.ContactoRepository;
import com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.useCase.ContactoUseCase;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ContactoUseCaseTest {

    //Imitar objeto falso e imita comportamiento
    @Mock
    private ContactoRepository repository;

    //Crea objeto real
    @InjectMocks
    private ContactoUseCase useCase;

    @Test
    void deberiaRetornarTodosLosContactos() {
        // Arrange
        Contacto contacto = new Contacto("1", "Juan", "juan@gmail.com", "123");
        when(repository.findAll()).thenReturn(Flux.just(contacto));

        // Act
        Flux<Contacto> resultado = useCase.findAll();

        // Assert
        StepVerifier.create(resultado)
                .expectNext(contacto)
                .verifyComplete();
    }

    @Test
    void deberiaRetornarContactoPorId() {
        // Arrange
        Contacto contacto = new Contacto("1", "Juan", "juan@gmail.com", "123");
        when(repository.findById("1")).thenReturn(Mono.just(contacto));

        // Act
        Mono<Contacto> resultado = useCase.findById("1");

        // Assert
        StepVerifier.create(resultado)
                .expectNext(contacto)
                .verifyComplete();
    }

    @Test
    void deberiaRetornarVacioSiNoExiste() {
        // Arrange
        when(repository.findById("999")).thenReturn(Mono.empty());

        // Act
        Mono<Contacto> resultado = useCase.findById("999");

        // Assert
        StepVerifier.create(resultado)
                .verifyComplete();
    }
}