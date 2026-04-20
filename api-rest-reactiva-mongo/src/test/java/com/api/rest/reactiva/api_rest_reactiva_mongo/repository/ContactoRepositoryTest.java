package com.api.rest.reactiva.api_rest_reactiva_mongo.repository;

import com.api.rest.reactiva.api_rest_reactiva_mongo.documents.Contacto;
import org.junit.jupiter.api.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.core.ReactiveMongoOperations;
import org.springframework.data.mongodb.core.ReactiveMongoTemplate;
import reactor.test.StepVerifier;

@SpringBootTest
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class ContactoRepositoryTest {

    @Autowired
    private ContactoRepository contactoRepository;

    @Autowired
    private ReactiveMongoOperations reactiveMongoOperations;

    @BeforeAll
    public void insertarDatos() {
        Contacto contacto1 = new Contacto();
        contacto1.setNombre("David");
        contacto1.setEmail("dav@dav.com");
        contacto1.setTelefono("123434345");

        Contacto contacto2 = new Contacto();
        contacto2.setNombre("David1");
        contacto2.setEmail("dav1@dav1.com");
        contacto2.setTelefono("123434345");

        Contacto contacto3 = new Contacto();
        contacto3.setNombre("David3");
        contacto3.setEmail("dav3@dav3.com");
        contacto3.setTelefono("123434345");

        Contacto contacto4 = new Contacto();
        contacto4.setNombre("David4");
        contacto4.setEmail("dav4@dav4.com");
        contacto4.setTelefono("123434345");

        Contacto contacto5 = new Contacto();
        contacto5.setNombre("David5");
        contacto5.setEmail("dav5@dav5.com");
        contacto5.setTelefono("123434345");

        //Guardar contactos

        StepVerifier.create(contactoRepository.insert(contacto1).log())
                .expectSubscription()
                .expectNextCount(1)
                .verifyComplete();

        StepVerifier.create(contactoRepository.save(contacto2).log())
                .expectSubscription()
                .expectNextCount(1)
                .verifyComplete();


        StepVerifier.create(contactoRepository.save(contacto3).log())
                .expectSubscription()
                .expectNextMatches(contacto -> contacto.getId()!= null && !contacto.getId().isBlank())
                .verifyComplete();

        StepVerifier.create(contactoRepository.save(contacto4).log())
                .expectSubscription()
                .expectNextCount(1)
                .verifyComplete();

        StepVerifier.create(contactoRepository.save(contacto5).log())
                .expectSubscription()
                .expectNextCount(1)
                .verifyComplete();

    }

    @Test
    @Order(1)
    public void testListarContactos() {
        StepVerifier.create(contactoRepository.findAll().log())
                .expectSubscription()
                .expectNextCount(5)
                .verifyComplete();
    }

    @Test
    @Order(2)
    public void testBuscarPorEmail() {
        StepVerifier.create(contactoRepository.findFirstByEmail("dav1@dav1.com").log())
                .expectSubscription()
                .expectNextMatches(contacto -> contacto.getNombre().equals("David1"))
                .verifyComplete();
    }

    @Test
    @Order(3)
    public void actualizarContacto() {
        StepVerifier.create(
                    contactoRepository.findFirstByEmail("dav1@dav1.com")
                            .map(contacto -> {
                                contacto.setTelefono("123434345");
                                return contacto;
                            }).flatMap(contacto ->  contactoRepository.save(contacto).log())
                )
                .expectSubscription()
                .expectNextMatches(contacto -> contacto.getTelefono().equals("123434345"))
                .verifyComplete();

    }

    @Test
    @Order(4)
    public void eliminarContactoPorId() {
        StepVerifier.create(
                    contactoRepository.findFirstByEmail("dav1@dav1.com")
                        .flatMap(contacto ->  contactoRepository.deleteById(contacto.getId()).log())
                )
                .expectSubscription()
                .verifyComplete();

    }

    @Test
    @Order(5)
    public void eliminarContacto() {
        StepVerifier.create(
                        contactoRepository.findFirstByEmail("dav2@dav2.com")
                                .flatMap(contacto ->  contactoRepository.delete(contacto).log())
                )
                .expectSubscription()
                .verifyComplete();

    }

    @AfterAll
    public void limpiarDatos() {
        StepVerifier.create(contactoRepository.deleteAll().log())
                .expectSubscription()
                .verifyComplete();
    }


}
