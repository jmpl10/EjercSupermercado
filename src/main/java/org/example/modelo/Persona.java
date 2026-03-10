package org.example.modelo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Persona {
    String nombre;
    String contrasena;
    Persona(String nombre, String contrasena){
        this.nombre=nombre;
        this.contrasena=contrasena;
    }
}
