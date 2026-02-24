package org.example.DAO;

import org.example.modelo.Cliente;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public class DaoClienteHash implements DaoClienteItf {
    //La clave de acceso es el nombre
    HashMap<String, Cliente> clientes = new HashMap<>();
    @Override
    public Cliente getCliente(String nombre) {
        return clientes.get(nombre);
    }

    @Override
    public boolean anadirCliente(Cliente cliente) {
        if (clientes.get(cliente.getNombre()) != null)
            return false;
        else
          clientes.put(cliente.getNombre(), cliente);
        return true;
    }

    @Override
    public List<Cliente> getClientes() {
        List<Cliente> lista= new java.util.ArrayList<>();
        Iterator<Cliente> cl= clientes.values().iterator();
        while (cl.hasNext())
            lista.add(cl.next());
        return lista;
     //  return clientes.values().stream().toList();


    }

}
