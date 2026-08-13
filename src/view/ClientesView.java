package view;

import connection.Conexion;
import controller.ClientesController;
import model.Clientes;

import java.util.ArrayList;

public class ClientesView
{
    ClientesController clientesController = new ClientesController();
    Conexion conexion = new Conexion();

    public void mostrar()
    {
        ArrayList<Clientes> listaClientes = new ArrayList<>();

        listaClientes= clientesController.mostrar();

        for (Clientes clientes : listaClientes)
        {
            System.out.println(clientes.getDocumento());
            System.out.println(clientes.getTelefono());
            System.out.println(clientes.getNombre());
            System.out.println(clientes.getId_clientes());
        }
    }

    static void main() {
        ClientesView clientesView = new ClientesView();
        clientesView.mostrar();
    }
}
