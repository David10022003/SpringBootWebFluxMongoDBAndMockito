package com.programacion.reactiva;

import org.reactivestreams.Subscription;
import reactor.core.publisher.BaseSubscriber;
import reactor.core.publisher.Flux;

import java.util.ArrayList;
import java.util.Arrays;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        //Sin contrapresion
        Flux<String> ciudades = Flux.fromIterable(
                new ArrayList<>(Arrays.asList("NewYork", "London", "Paris", "Toronto", "Rome"))
        );

        ciudades.log().subscribe();


        //Con contrapresion (Es para indicar cuantos elementos queremos extraer de un flux)
        Flux<Integer> flux = Flux.range(1, 100).log();
        flux.subscribe(
            new BaseSubscriber<Integer>() {

                //Extraer numero de elementos de un flux
                @Override
                protected void hookOnSubscribe(Subscription subscription) {
                    request(15);
                }

                //Hacer alguna accion con una coincidencia dentro del flux
                protected void hookOnNext(Integer value) {
                    if(value ==5){
                        cancel();
                    }
                }

            }
        );

    }
}