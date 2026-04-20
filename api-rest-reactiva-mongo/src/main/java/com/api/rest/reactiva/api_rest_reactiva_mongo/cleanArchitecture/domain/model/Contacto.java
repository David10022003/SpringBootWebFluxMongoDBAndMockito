package com.api.rest.reactiva.api_rest_reactiva_mongo.cleanArchitecture.domain.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Contacto {
    private String id;
    private String nombre;
    private String email;
    private String telefono;
}
