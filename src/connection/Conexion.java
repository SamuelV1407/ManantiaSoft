package connection;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexion
{
    public Connection getConexion()
    {

        Connection con = null;
        try
        {
            Class.forName("com.mysql.cj.jdbc.Driver");
            con = DriverManager.getConnection("jdbc:mysql://localhost:3306/manantiasoft","root","");

        }
        catch (Exception e)
        {
            System.out.println("Error em la conexion:");
            e.printStackTrace();
        }

        return con;
    }
}