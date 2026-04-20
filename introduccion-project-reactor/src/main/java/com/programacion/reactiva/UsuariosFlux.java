package com.programacion.reactiva;

import org.slf4j.LoggerFactory;
import reactor.core.publisher.Flux;

import org.slf4j.Logger;

public class UsuariosFlux {

    private static final Logger LOG = LoggerFactory.getLogger(UsuariosFlux.class);

    public static void main(String[] args) {

        String[] nombresList = new String[] {"Pedro Pascal", "Pedro Colombia", "Pedro Pascal", "Lucia Lopez"};

        Flux<String> nombres = Flux.fromArray(nombresList);
        Flux<UsuarioFlux> usuarios = nombres.map(
                nombre -> {
                        String[] temp = nombre.split(" ");
                        return new UsuarioFlux(temp[0], temp[1]);
                    }
                )
                .filter(usuario -> !usuario.getApellido().equalsIgnoreCase("Colombia"))
                .doOnNext(usuario -> {

                    if(usuario.getApellido() == null || usuario.getApellido().isBlank() ||
                       usuario.getNombre() == null || usuario.getNombre().isBlank()) {
                        throw new RuntimeException("El nombre y/o apellido no pueden ser nulos");
                    }

                    System.out.println(usuario.toString());

                });

        usuarios.subscribe(
                data -> LOG.info(data.toString()), error -> LOG.error(error.getMessage()),
                () ->LOG.info("Se ha finalizado la ejecución de Flux")
        );


    }
}
