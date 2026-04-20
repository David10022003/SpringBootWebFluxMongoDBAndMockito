package com.api.rest.reactivas.api_rest_reactiva_anotaciones.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;

import java.awt.*;
import java.time.Duration;

@RestController
@RequestMapping("/hello")
public class HelloController {

    @GetMapping("/mono")
    public Mono<String> getMono() {
        return Mono.just("Bienvenidos");
    }

    @GetMapping(value = "/flux")
    public Flux<String> getFlux() {
        return Flux.just("Bienvenidos ", "todos ", "todos ")
                .delayElements(Duration.ofSeconds(1)).log();
    }

}
