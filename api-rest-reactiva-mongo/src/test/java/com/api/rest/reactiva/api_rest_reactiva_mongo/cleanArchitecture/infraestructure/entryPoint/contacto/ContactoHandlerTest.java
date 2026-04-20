package com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.infraestructure.entryPoint.contacto;

import com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.domain.model.Contacto;
import com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.useCase.ContactoUseCase;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webflux.test.autoconfigure.WebFluxTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.reactive.server.WebTestClient;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import static org.mockito.Mockito.when;

@WebFluxTest
class ContactoHandlerTest {

    @Autowired
    private WebTestClient webTestClient;

    //Crear unida funcional
    @MockitoBean
    private ContactoUseCase useCase;

    @Test
    void deberiaRetornarListaDeContactos() {
        // Arrange
        Contacto contacto = new Contacto("1", "Juan", "juan@gmail.com", "123");
        when(useCase.findAll()).thenReturn(Flux.just(contacto));

        // Act & Assert
        webTestClient.get()
                .uri("/api/v1/contactos")
                .accept(MediaType.APPLICATION_JSON)
                .exchange()
                .expectStatus().isOk()
                .expectBodyList(Contacto.class)
                .hasSize(1);
    }

    @Test
    void deberiaRetornar404SiNoExisteContacto() {
        // Arrange
        when(useCase.findById("999")).thenReturn(Mono.empty());

        // Act & Assert
        webTestClient.get()
                .uri("/api/v1/contactos/999")
                .exchange()
                .expectStatus().isNotFound();
    }
}