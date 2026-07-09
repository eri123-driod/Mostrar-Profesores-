package org.example.dao;

import org.example.config.Conexion;
import org.example.modelo.Profesor;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;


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
    public ArrayList<Profesor> extraerProfesores(){
        ArrayList<Profesor> profesoresBD = new ArrayList<Profesor>();
        String sql = "SELECT * FROM profesor"; // Asegúrate de que tu tabla se llame 'profesor'

        try (Connection conexion = Conexion.conectar();
             PreparedStatement stm = conexion.prepareStatement(sql);
             ResultSet rs = stm.executeQuery()) {

            while(rs.next()){
                Profesor profesor = new Profesor();

                profesor.setNumEmpleado(rs.getInt("numEmpleado"));
                profesor.setNombre(rs.getString("nombre"));
                profesor.setEdad(rs.getInt("edad"));
                profesor.setPuesto(rs.getString("puesto"));
                profesor.setCedulaprofesional(rs.getString("cedulaprofesional"));

                profesoresBD.add(profesor);
            }

        } catch (SQLException err){
            System.out.println("Error al extraer los datos de los profesores: " + err.getMessage());
        }
        return profesoresBD;
    }

}

