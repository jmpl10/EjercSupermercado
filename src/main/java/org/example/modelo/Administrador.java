package org.example.modelo;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class Administrador extends Persona{
    public Administrador(String nombre, String contrasena){
        super(nombre, contrasena);
    }
}
