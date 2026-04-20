package com.api.rest.reactiva.api_rest_reactiva_mongo.documents;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;


@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection = "contacto")
@EqualsAndHashCode
@ToString
public class Contacto {

    @Id
    private String id;
    private String nombre;
    private String email;
    private String telefono;

}
