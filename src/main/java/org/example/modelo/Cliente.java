package org.example.modelo;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
@Data
@NoArgsConstructor
public class Cliente extends Persona{
ArrayList<Compra> productosComprados;
ArrayList<Compra> carritoDeCompras;
public Cliente(String nombre, String contrasena){
    this.nombre=nombre;
    this.contrasena=contrasena;
    productosComprados=new ArrayList<>();
}
}
