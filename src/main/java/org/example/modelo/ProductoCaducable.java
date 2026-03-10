package org.example.modelo;

public class ProductoCaducable extends Producto{
    Fecha fechaCaducidad;
    public ProductoCaducable(String nombre, double precio, int stock,
                      int diasCaducidad){
        super (nombre, precio, stock);
        fechaCaducidad=new Fecha();
        fechaCaducidad.anadirDias(diasCaducidad);
    }
}
