package org.example.modelo;

public class Compra {
    Producto producto;
    double precio;
    int cantidad;
    Fecha fechaCompra;

    public Compra(Producto producto, double precio, int cantidad) {
        this.producto = producto;
        this.precio = precio;
        this.cantidad = cantidad;
        fechaCompra=new Fecha();
    }
}
