package org.example.DAO;

import org.example.modelo.Producto;

import java.util.ArrayList;
import java.util.List;

public class DaoProductos implements DaoProductosItf {
    ArrayList<Producto> productos = new ArrayList<>();
    @Override
    public List<Producto> getProductos() {
        return productos;
    }
    @Override
    public boolean anadirProducto(Producto producto) {
        if (!productos.contains(producto)) {
            productos.add(producto);
            return true;
        } else return false;
    }
}
