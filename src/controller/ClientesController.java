package controller;

import connection.Conexion;
import model.Clientes;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

public class ClientesController
{
    private Conexion conexion = new Conexion();

    //metodo de agregar
    public void agregar(Clientes clientes)
    {
        Connection con = conexion.getConexion();

        String query = "INSERT INTO clientes (documento, telefono, nombre) VALUES (?,?,?,)";

        try {
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, clientes.getDocumento());
            pst.setString(2, clientes.getTelefono());
            pst.setString(3, clientes.getNombre());
            int resultado = pst.executeUpdate();

            if (resultado > 0)
            {
                JOptionPane.showMessageDialog(null, "Cliente agregado correctamente");
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Error al agregar cliente");
            }

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public void eliminar(int id)
    {
        Connection con = conexion.getConexion();

        String query = "DELETE FROM clientes WHERE id_clientes =?,";
        try
        {
            PreparedStatement pst = con.prepareStatement(query);
            pst.setInt( 1, id);
            int resultado = pst.executeUpdate();

            if ( resultado > 0)
            {
                JOptionPane.showMessageDialog(null, "Cliene eliminaod correctamente");
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Error al eliminar cliente");
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public void editar(Clientes clientes)
    {
        Connection con = conexion.getConexion();

        String query = "UPDATE clientes SET documento = ?, telefono = ?, nombre = ? WHERE id_cliente = ?)";

        try
        {
            PreparedStatement pst = con.prepareStatement(query);

            pst.setString(1, clientes.getDocumento());
            pst.setString(2, clientes.getTelefono());
            pst.setString(3, clientes.getNombre());

            pst.setInt(4, clientes.getId_clientes());
            int resultado = pst.executeUpdate();

            if (resultado > 0)
            {
                JOptionPane.showMessageDialog(null, "Cliente actualizado correctamente");
            }
            else
            {
                JOptionPane.showMessageDialog(null, "Error al actualizar cliente");
            }

        }
        catch (Exception e)
        {
            e.printStackTrace();
        }
    }

    public ArrayList<Clientes> mostrar ()
    {
        ArrayList<Clientes> listaClientes = new ArrayList<>();

        Connection con = conexion.getConexion();

        String query = "SELECT * FROM clientes";

        try
        {
            PreparedStatement pst = con.prepareStatement(query);
            ResultSet rs = pst.executeQuery();

            while(rs.next())
            {
                Clientes clientes = new Clientes(
                        rs.getInt("id_cliente"),
                        rs.getString("documento"),
                        rs.getString("telefono"),
                        rs.getString("nombre")
                );

                listaClientes.add(clientes);
            }
        }
        catch (Exception e)
        {
            e.printStackTrace();
        }

        return listaClientes;
    }

}