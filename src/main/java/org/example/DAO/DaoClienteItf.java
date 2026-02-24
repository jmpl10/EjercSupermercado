package org.example.DAO;

import org.example.modelo.Cliente;

import java.util.List;

public interface DaoClienteItf {
    Cliente getCliente(String nombre);
    boolean anadirCliente(Cliente cliente);
    List<Cliente> getClientes();
}
