package org.example.ui;

import org.example.modelo.Cliente;
import org.example.modelo.Producto;
import org.example.modelo.ProductoCaducable;
import org.example.servicio.ServicioSupermercado;

import java.util.List;

public class AplicSupermercado {
    ServicioSupermercado ss;

    AplicSupermercado (){
        ss= new ServicioSupermercado();
     }
    void menu1(TecladoGrafico t){
        int opc=0;
        do {
            String msgs[] = {"SALIR", "Usuario Normal", "Administrador"};
            opc = t.botonSeleccion(msgs);
            if (opc == 1)
                menuUsuarioNormal(t);
            else if (opc == 2)
                accesoAdministrador(t);
        }while(opc!=0);
    }

    private void accesoAdministrador(TecladoGrafico t) {
        t.mostrarMsg("Menu usuario Administrador \n ");
        String nombre = t.leerString("Dar el nombre del administrador");
        String password = t.leerString("Dar el password");
        if (ss.validarAdministrador(nombre, password)) {
            t.mostrarMsg("OK");
            menuAdministrador(t);
        }
        else
            t.mostrarMsg("Error");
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
                String listaProds=ss.getProductos();
                t.mostrarMsg("listar Productos\n"+ listaProds);
            }
            case 1-> t.mostrarMsg("comprar");
        }
    }
    private void menuAdministrador(TecladoGrafico t) {
        String msgs2[]={"listar Producto","Anadir Producto","Anadir producto con Caducidad",
        "listar Clientes", "Salir"};
        int opc=t.menuSeleccion(msgs2);
        switch (opc){
            case 0-> {
                String listaProds=ss.getProductos();
                t.mostrarMsg("listar Productos\n"+ listaProds);
            }
            case 1-> {
                t.mostrarMsg("Anadir Producto ");
                menuAnadirProducto(t);
            }
            case 2-> {
                t.mostrarMsg("Anadir Producto Caducable");
                menuAnadirProductoCaducable(t);
            }
            case 3-> {

            }
        }
    }
    void menuAnadirProducto(TecladoGrafico t){
        String nombre= t.leerString("Dar el nombre producto");
         int stock= t.leerInt("Dar el stock producto");
        double precio= t.leerDouble("Dar el precio por unidad");
        Producto p= new Producto(nombre,  precio, stock);
        ss.anadirProducto(p);
    }
    void menuAnadirProductoCaducable(TecladoGrafico t){
        String nombre= t.leerString("Dar el nombre producto");
        int stock= t.leerInt("Dar el stock producto");
        double precio= t.leerDouble("Dar el precio por unidad");
        int diasCaducidad= t.leerInt("Dar el numero de dias de caducidad");
        Producto p= new ProductoCaducable(nombre,  precio, stock, diasCaducidad);
        ss.anadirProducto(p);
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
