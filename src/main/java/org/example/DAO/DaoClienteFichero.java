package org.example.DAO;

import org.example.Comunes;
import org.example.modelo.Cliente;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.List;

public class DaoClienteFichero implements DaoClienteItf {
    @Override
    public Cliente getCliente(String nombre) {
        try (BufferedReader br= new BufferedReader(new FileReader(Comunes.NOMFICHCLIENTES))){
            //Leer el fichero y buscar el nombre
        }
        catch (Exception e){}
        return null;
    }

    @Override
    public boolean anadirCliente(Cliente cliente) {
        return false;
    }

    @Override
    public List<Cliente> getClientes() {
        try (BufferedReader br= new BufferedReader(new FileReader(Comunes.NOMFICHCLIENTES))){
            //Leer el fichero y buscar el nombre
        }
        catch (Exception e){}
        return null;
    }
}
