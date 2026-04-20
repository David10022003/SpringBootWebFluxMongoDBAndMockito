package com.transformacion.flujos;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {



    public static void main(String[] args) {

        //Uso de Map (Map convierte elementos a como los necesitamos, a partir de un elemento de entrada, devuelve uno de salida, no desenvuelve)
        //Para trabajar con peticiones sincronas y/o que con un elemento devuelva 1 elemento se utiliza map
        //Uso de Filter (Filter lo que hace es unicamente devolver elementos a partir de una expresion)
        System.out.println("-------------MAP Y FILTER--------------");
        Flux.fromArray(new String[]{"David", "Sara", "Paula"})
                .filter(nombre -> nombre.length() <5)
                .map(String::toUpperCase)
                .subscribe(System.out::println);

        //Uso de FlatMap (FlatMap es para convertir elementos pero a partir de un elemento puede devolver varios elementos convertidos y los desenvuelve
        //Para trabajar con peticiones asincronas y/o que un elemento devuelva varios elementos, utiliza flatmap
        // como por ejemplo elementos flux o mono a los cuales debe suscribirse)
        System.out.println("----------------FLATMAP----------------");
        Flux.fromArray(new String[]{"David", "Sara", "Paula"})
                .flatMap(nombre -> ponerNombreModificadoEnMono(nombre))
                .subscribe(System.out::println);

        //Uso de merge (Merge combina elementos de forma secuencial) (David, Sara, Paula, Arias, Rueda, Hola)
        System.out.println("-----------------MERGE-----------------");
        Flux<String> flux1 = Flux.fromArray(new String[]{"David", "Sara", "Paula"});
        Flux<String> flux2 = Flux.fromArray(new String[]{"Arias", "Rueda", "Hola"});

        Flux<String> fluxMerge = Flux.merge(flux1, flux2);
        fluxMerge.subscribe(System.out::println);

        //Uso de concat (Concat respeta el orden uniendo los elementos del primer flux y luego los del segundo mientras que merge no, va agregando como va llegando?
        System.out.println("-----------------CONCAT-----------------");
        Flux<String> flux11 = Flux.fromArray(new String[]{"David", "Sara", "Paula"});
        Flux<String> flux21 = Flux.fromArray(new String[]{"Arias", "Rueda", "Hola"});

        Flux<String> fluxMerge1 = Flux.concat(flux11, flux21);
        fluxMerge1.subscribe(System.out::println);

        //Uso de ZIP (El zip lo que hace es que a partir de dos elementos devuelve otro elemento, basicamente a partir de dos elementos crea una tupla
        // (valor, valor))
        System.out.println("-----------------ZIP-----------------");
        Flux<String> flux111 = Flux.fromArray(new String[]{"David", "Sara", "Paula"});
        Flux<String> flux211 = Flux.fromArray(new String[]{"Arias", "Rueda"});

        Flux<String> fluxMerge11 = Flux.zip(flux111, flux211, (f1, f2) -> {
            return f1.concat(" ").concat(f2);
        });
        fluxMerge11.subscribe(System.out::println);


    }

    private static Mono<String> ponerNombreModificadoEnMono(String nombre) {
        return Mono.just(nombre.concat(" Modificado"));
    }

}