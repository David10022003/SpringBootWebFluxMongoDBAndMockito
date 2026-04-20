import com.step.verifier.ServicioSencillo;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.test.StepVerifier;

import java.time.Duration;


public class PruebasServiciosSimple {


    ServicioSencillo servicioSencillo = new ServicioSencillo();

    @Test
    void testMono(){
        Mono<String> uno = servicioSencillo.buscarUno();
        StepVerifier.create(uno).expectNext("hola").verifyComplete();
    }

    @Test
    void testFlux() {
        Flux<String> flux = servicioSencillo.buscarTodos();
        StepVerifier.create(flux)
                .expectNext("hola")
                .expectNext("que")
                .expectNext("tal")
                .expectNext("estas")
                .expectNext("?")
                .verifyComplete();
    }

    @Test
    void testFluxLento() {
        Flux<String> fluxLento = servicioSencillo.buscarTodosLento();
        StepVerifier.create(fluxLento)
                .expectNext("hola")
                .thenAwait(Duration.ofSeconds(1))
                .expectNext("que")
                .thenAwait(Duration.ofSeconds(1))
                .expectNext("tal")
                .thenAwait(Duration.ofSeconds(1))
                .expectNext("estas")
                .thenAwait(Duration.ofSeconds(1))
                .expectNext("?")
                .thenAwait(Duration.ofSeconds(1))
                .verifyComplete();
    }

}
