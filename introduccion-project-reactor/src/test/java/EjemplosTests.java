import org.junit.jupiter.api.Test;
import reactor.core.publisher.Flux;
import reactor.test.StepVerifier;

public class EjemplosTests {

    @Test
    public void testFlux() {
      Flux<String> fluxTest = Flux.just("a", "b", "c");

      //Crear la prueba
        StepVerifier.create(fluxTest)

        //Verifica valores (solo 1)
        .expectNext("a")
        .expectNext("b")
        .expectNext("c")
        //.expectNext("d")
        .expectComplete()
        .verify();
    }


    @Test
    public void testStringFlux() {
        Flux<String> fluxTest = Flux.just("David", "Sara", "Esteban", "Paula")
                .filter(s -> s.length() > 4)
                .map(nombre -> nombre.toUpperCase());

        StepVerifier.create(fluxTest)


                //Verifica condiciones (solo 1)
                //.expectNextMatches(nombre -> nombre.length() > 4)

                //Verifica condicion con todos los elementos para definir de forma automatica cuales quedan y cuales no
                .thenConsumeWhile(nombre -> nombre.length() > 4)


                .expectComplete()
                .verify();

    }
}
