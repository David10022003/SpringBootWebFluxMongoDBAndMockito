package com.programacion.reactiva;

import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws InterruptedException {

        //Observadores frios
        //No hace nada hasta que el suscriptor se suscriba y para cada suscriptor se van a emitir los datos desde cero
        Flux<String> netFlux = Flux.fromStream(Main::getVideo)
                .delayElements(Duration.ofSeconds(2));

        netFlux.subscribe(part -> System.out.println("Suscriber 1: " + part));

        Thread.sleep(5000);
        netFlux.subscribe(part -> System.out.println("Suscriber 2: " + part));

        Thread.sleep(5000);


        //Observadores calientes
        //Inicia la ejecución con el primer suscriptor y el suscriptor que se une va a obtener los elementos a partir del elemento
        // que ya estpa procesando el publisher
        Flux<String> netFlux1 = Flux.fromStream(Main::getVideo)
                .delayElements(Duration.ofSeconds(2))
                .share();

        netFlux1.subscribe(part -> System.out.println("Suscriber 1: " + part));

        Thread.sleep(5000);
        netFlux1.subscribe(part -> System.out.println("Suscriber 2: " + part));

        Thread.sleep(5000);


        //Me indica la minima cantidad de suscriptores que debo tener para poder iniciar la publicación
        Flux<String> netFlux3 = Flux.fromStream(Main::getVideo)
                .delayElements(Duration.ofSeconds(2))
                .publish()
                .refCount(2);

        netFlux3.subscribe(part -> System.out.println("Suscriber 1: " + part));
        Thread.sleep(5000);
        netFlux3.subscribe(part -> System.out.println("Suscriber 2: " + part));


        netFlux3.blockLast();


    }

    private static Stream<String> getVideo() {
        System.out.println("Request para el video");
        return Stream.of("part 1", "part 2", "part 3",  "part 4", "part 5");
    }

}