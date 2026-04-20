package com.ejemplo.reactivo.ejemplo_thymeleaf_reactive;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Producto {

    private int numero;
    private String concepto;
    private int importe;
}
