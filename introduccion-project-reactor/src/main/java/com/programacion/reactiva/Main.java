package com.programacion.reactiva;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.util.ArrayList;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        List<Integer> elementosMono = new ArrayList<>();
        List<Integer> elementosFlux = new ArrayList<>();

        //Crear mono (emite de 0 a 1 elementos)
        Mono<Integer> mono = Mono.just(121);

        //Crear flux (emite de 0 a n elementos)
        Flux<Integer> flux = Flux.just(12,134,354,3456,7,3,12,4,5);

        //Sucribirse a Mono
        mono.subscribe(elementosMono::add);
        flux.subscribe(elementosFlux::add);

        System.out.println(elementosMono);
        System.out.println(elementosFlux);


    }
}