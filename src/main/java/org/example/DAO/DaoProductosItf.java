package org.example.DAO;

import org.example.modelo.Producto;
import java.util.List;

public interface DaoProductosItf {
    List<Producto> getProductos();
    boolean anadirProducto(Producto producto);

}
