package com.ejemplo.reactivo.ejemplo_thymeleaf_reactive;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    public Flux<Producto> findAll() {
        Flux<Producto> flux1 = productoRepository.findAll();
        Flux<Producto> flux2 = productoRepository.findOthers();

        return Flux.merge(flux1, flux2);
    }
}
