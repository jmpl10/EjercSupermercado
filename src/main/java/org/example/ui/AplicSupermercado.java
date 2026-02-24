package org.example.ui;

import org.example.modelo.Cliente;
import org.example.modelo.Producto;
import org.example.servicio.ServicioSupermercado;

import java.util.List;

public class AplicSupermercado {
    ServicioSupermercado ss= new ServicioSupermercado();
    void menu1(TecladoGrafico t){
        int opc=0;
        do {
            String msgs[] = {"SALIR", "Usuario Normal", "Administrador"};
            opc = t.botonSeleccion(msgs);
            if (opc == 1)
                menuUsuarioNormal(t);
            else if (opc == 2)
                menuAdministrador(t);
        }while(opc!=0);
    }

    private void menuAdministrador(TecladoGrafico t) {
        t.mostrarMsg("Menu usuario Administrador \n ");
    }

    private void menuUsuarioNormal(TecladoGrafico t) {
        String msgs[]={"Registro","Acceso"};
       int n=t.botonSeleccion(msgs);
        System.out.println("Opcion elegida:"+n);
       if (n==0)
           registro(t);
       else
           acceso(t);
    }

    private void acceso(TecladoGrafico t) {
        String nombre= t.leerString("Dar el nombre cliente");
        String password=t.leerString("Dar el password");
        if ( ss.validarCliente(nombre, password)){
            t.mostrarMsg("OK");
            menuCliente(t);
        }
        else
            t.mostrarMsg("ERROR");  
        
    }

    private void menuCliente(TecladoGrafico t) {
        String msgs2[]={"listar Productos","comprar"};
        int opc=t.menuSeleccion(msgs2);
        switch (opc){
            case 0-> {
                t.mostrarMsg("listar Productos");
                List<Producto> listaProds=ss.getProductos();
            }
            case 1-> t.mostrarMsg("comprar");
        }

    }

    private void registro(TecladoGrafico t) {
        String nombre= t.leerString("Dar el nombre cliente");
        String password=t.leerString("Dar el password");
        Cliente c= new Cliente(nombre,password);
        if (ss.anadirCliente(c))
            t.mostrarMsg("OK");
        else
            t.mostrarMsg("ERROR");

    }

    public static void main(String[] args) {
        TecladoGrafico t= new TecladoGrafico();
        AplicSupermercado a= new AplicSupermercado();
        a.menu1(t);
    }
}
