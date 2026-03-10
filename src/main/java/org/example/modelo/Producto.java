package org.example.modelo;

import lombok.Data;

import java.util.Objects;

@Data
public class Producto {
    String nombre;
    double precio;
    int stock;
    double descuentoEnOferta;
    boolean enOferta;
    public Producto (String nombre, double precio, int stock){
        this.nombre=nombre;
        this.precio=precio;
        this.stock=stock;
        this.descuentoEnOferta=10;
        enOferta=false;
    }
    double getPrecioOferta(){
        return precio * (1 - descuentoEnOferta);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Producto producto = (Producto) o;
        return Objects.equals(nombre, producto.nombre);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(nombre);
    }
}
