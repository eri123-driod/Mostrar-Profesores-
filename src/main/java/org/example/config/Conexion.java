package org.example.config;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {
    private static final String url = "jdbc:mysql://localhost:3306/universidad";
    private static final String usuario = "root";
    private static String password = "Erick18//?=";

    //thorws es lanzar lanzando a quien mande llamar osea con el main
    //try catch es manejo de errores

    public static Connection conectar()  {
        Connection conexion = null;

        try{
            conexion = DriverManager.getConnection(url,usuario,password);
            System.out.println("Conexion correcta a MySQL");
        }
        catch (SQLException err)
        {
            System.out.println("Error al conetarse a MySQL "+ err.getMessage());
        }

        return conexion;
    }
}
