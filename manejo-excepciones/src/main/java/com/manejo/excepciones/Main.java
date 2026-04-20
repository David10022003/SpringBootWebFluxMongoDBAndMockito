package com.manejo.excepciones;

import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        System.out.println("-------------Error Return-------------------");
        //Manejo de errores con ErrorReturn
        Flux.just(2,7,10)
                .concatWith(Flux.error(new RuntimeException("error")))
                .concatWith(Mono.just(12))
                .onErrorReturn(-100)
                .concatWith(Mono.just(12))
                .log()
                .subscribe();

        System.out.println("-------------Error Resume-------------------");
        //Manejo de errores con ErrorResume (Devuelve un valor fijo en el error)
        Flux.just(2,7,10)
                .concatWith(Flux.error(new RuntimeException("error")))
                .concatWith(Mono.just(12))
                .onErrorResume(err -> {
                    System.out.println("Error: " + err);
                    return Mono.just(-1000);
                })
                .concatWith(Mono.just(12))
                .log()
                .subscribe();


        System.out.println("-------------Error Resume-------------------");
        //Manejo de errores con ErrorResume (Devuelve el resultado de una expresion en el error)
        Flux.just(2,7,10)
                .concatWith(Flux.error(new RuntimeException("error")))
                .concatWith(Mono.just(12))
                .onErrorResume(err -> {
                    System.out.println("Error: " + err);
                    return Mono.just(-1000);
                })
                .log()
                .subscribe();


        System.out.println("-------------Error Continue-------------------");
        //Manejo de errores con ErrorContinue (Devuelve omite y elimina del resultado al valor del error)
        Flux.just(2,7,10,8,0,12,22,0,24)
                .map(element -> {
                    if(element == 0)
                        throw new RuntimeException("Excepcion, elemento == 0");
                    return element;
                })
                .onErrorContinue((exception, element) -> {
                    System.out.println("Error: " + exception);
                    System.out.println("El elemento que causa la excepcion es: " + element);
                })
                .log()
                .subscribe();


        System.out.println("-------------Error MAP-------------------");
        //Manejo de errores con ErrorContinue (Devuelve convierte una excepción en la que queramos como una customizada)
        Flux.just(2,7,10,8,0,12,22,0,24)
                .map(element -> {
                    if(element == 8)
                        throw new RuntimeException("Excepcion, elemento == 0");
                    return element;
                })
                .onErrorMap(exception -> {
                    System.out.println("Error: " + exception);
                    return new RuntimeException("El elemento que causa la excepcion es: ");
                })
                .log()
                .subscribe();

    }
}