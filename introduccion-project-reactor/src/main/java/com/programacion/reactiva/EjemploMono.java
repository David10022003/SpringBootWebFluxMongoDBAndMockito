package com.programacion.reactiva;

import reactor.core.publisher.Mono;

public class EjemploMono {
    public static void main(String[] args) {

        //Just emite el elemento inmediatamente cuando se ejecuta el codigo (ejecuta al inicio y a todos les da el mismo resultado)
        Mono<String> mono = Mono.just(System.currentTimeMillis() + "");

        mono.subscribe(
                data -> System.out.println("Exitoso just: " + data),
                err -> System.out.println("Error just: " + err),
                () -> System.out.println("Completado just")
        );


        // FromSuplier emite el elemento necesariamente cuando alguien se suscribe (los resultados pueden variar dependiendo el momento de ejecución)

        Mono<String> mono1 = Mono.fromSupplier(() -> System.currentTimeMillis() + "");

        mono1.subscribe(
                data -> System.out.println("Exitoso fromsuplier: " + data),
                err -> System.out.println("Error fromsuplier: " + err),
                () -> System.out.println("Completado fromsuplier")
        );

        mono.subscribe(
                data -> System.out.println("Exitoso just: " + data),
                err -> System.out.println("Error just: " + err),
                () -> System.out.println("Completado just")
        );

        mono1.subscribe(
                data -> System.out.println("Exitoso fromsuplier: " + data),
                err -> System.out.println("Error fromsuplier: " + err),
                () -> System.out.println("Completado fromsuplier")
        );

        /*String monostr = mono.block();
        System.out.println(monostr);*/

    }
}
