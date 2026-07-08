package org.example.dao;

import org.example.config.Conexion;
import org.example.modelo.Profesor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;


public class ProfesorDAO {

        public boolean nuevoProfesor(Profesor profesor ){
            boolean registrado=false;
            String sql="INSERT INTO profesor VALUES (?,?,?,?,?)";

            try(Connection conexion = Conexion.conectar();
                PreparedStatement stm = conexion.prepareStatement(sql);){
                stm.setInt(1, profesor.getNumEmpleado());
                stm.setString(2, profesor.getNombre());
                stm.setInt(3, profesor.getEdad());
                stm.setString(4, profesor.getPuesto());
                stm. setString(5,profesor.getCedulaprofesional());
                stm.executeUpdate();
                System.out.println("Profesor agregado correctamente");
            }
            catch (SQLException err){
                System.out.println("Error al agregar un nuevo Profesor" + err.getMessage());

            }

            return registrado;
        }

}

