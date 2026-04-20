package com.programacion.reactiva;

import reactor.core.publisher.Flux;

public class EjemploFlux {
    public static void main(String[] args) {


        Flux<String> flux = Flux.fromArray(new String[]{"data1", "data2", "data3"});
        flux.subscribe(
                data -> System.out.println("Elemento: "  + data)
        );

        flux.map(
                data -> data+" 10"
        ).subscribe(
                data -> System.out.println("Elemento: "  + data)
        );

        flux.doOnNext(data -> data += " 10" ).subscribe(
                System.out::println
        );


    }
}
