package org.example.servicio;

import org.example.Comunes;
import org.example.DAO.*;
import org.example.modelo.Administrador;
import org.example.modelo.Cliente;
import org.example.modelo.Producto;
import org.example.modelo.ProductoCaducable;

import java.util.List;

public class ServicioSupermercado {
    DaoClienteItf daoCliente= new DaoClienteHash();
    DaoProductosItf daoProducto= new DaoProductos();
    public boolean anadirCliente(Cliente c){
        return daoCliente.anadirCliente(c);
    }

    public Cliente obtenerCliente(String nombre) {
        return daoCliente.getCliente(nombre);
    }
    public boolean validarCliente(String nombre, String password) {
        Cliente c=daoCliente.getCliente(nombre);
        if (c!=null && c.getContrasena().equals(password))
            return true;
        else
            return false;
    }
    List<Cliente> getClientes() throws Exception{
        List<Cliente> c= daoCliente.getClientes();
        if (daoCliente.getClientes()==null)
            throw new Exception ("No hay clientes");
        return daoCliente.getClientes();
    }
    public String getProductos(){
        String nombresProductos="";
        for (Producto p: daoProducto.getProductos())
            if (p instanceof ProductoCaducable)
              nombresProductos+="C-"+p.getNombre()+"\n ";
            else
              nombresProductos+="N-"+p.getNombre()+"\n ";
        return nombresProductos;
    }
    public boolean validarAdministrador( String nombre, String password){
        Administrador admin= new Administrador(Comunes.NOMADMINISTRADOR, Comunes.PASSADMINISTRADOR);
        return admin.getNombre().equals(nombre) && admin.getContrasena().equals(password);
    }

    public void anadirProducto(Producto p) {
        daoProducto.anadirProducto(p);

    }
}
