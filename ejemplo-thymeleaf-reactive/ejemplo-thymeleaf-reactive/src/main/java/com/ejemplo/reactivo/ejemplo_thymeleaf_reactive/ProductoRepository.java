package com.ejemplo.reactivo.ejemplo_thymeleaf_reactive;

import org.springframework.stereotype.Repository;
import reactor.core.publisher.Flux;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

@Repository
public class ProductoRepository {

    private static List<Producto> productos = new ArrayList<>();
    private static List<Producto> productos2 = new ArrayList<>();

    static {
        productos.add(new Producto(1, "ordenador", 200));
        productos.add(new Producto(2, "tablet", 300));
        productos.add(new Producto(3, "audifonos", 300));

        productos2.add(new Producto(4, "movil", 200));
        productos2.add(new Producto(5, "teclado", 30));
        productos2.add(new Producto(6, "mouse", 30));
    }

    public Flux<Producto> findAll() {
        return Flux.fromIterable(productos).delayElements(Duration.ofSeconds(3));
    }

    public Flux<Producto> findOthers() {
        return Flux.fromIterable(productos2).delayElements(Duration.ofSeconds(4));
    }

}
