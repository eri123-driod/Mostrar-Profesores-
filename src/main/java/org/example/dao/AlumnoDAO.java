package org.example.dao;

import org.example.config.Conexion;
import org.example.modelo.Alumno;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class  AlumnoDAO
{
    public boolean nuevoAlumno(Alumno alumno ){
        boolean registrado=false;
        String sql="INSERT INTO alumno VALUES (?,?,?,?,?)";

        try(Connection conexion = Conexion.conectar();
            PreparedStatement stm = conexion.prepareStatement(sql);){
            stm.setInt(1, alumno.getNumExpediente());
            stm.setString(2, alumno.getNombre());
            stm.setInt(3, alumno.getEdad());
            stm.setString(4, alumno.getCarrera());
            stm. setInt(5,alumno.getCuatrimestre());
            stm.executeUpdate();
            System.out.println("Alumno agregado correctamente");
        }
        catch (SQLException err){
            System.out.println("Error al agregar alumno" + err.getMessage());

        }

        return registrado;
    }

    public ArrayList <Alumno> extraerAlumnos(){
        ArrayList<Alumno> alumnoBD= new ArrayList<Alumno>();
        String sql="SELECT * FROM alumno";
        try(Connection conexion = Conexion.conectar();
        PreparedStatement stm = conexion.prepareStatement(sql);
            ResultSet rs = stm.executeQuery()) {
            while(rs.next()){
                Alumno alumno=new Alumno();
                alumno.setNumExpediente(rs.getInt("numExpediente"));
                alumno.setNombre(rs.getString("nombre"));
                alumno.setEdad(rs.getInt(("edad")));
                alumno.setCarrera(rs.getString("carrera"));
                alumno.setCuatrimestre(rs.getInt("cuatrimestre"));
                alumnoBD.add(alumno);
            }

        }catch (SQLException err){
            System.out.println("Error al extraer los datos: "+err.getMessage());
        }
        return alumnoBD;
    }
    public boolean actualizarAlumno(Alumno alumno){
        boolean actualizado = false;
        String sql = "UPDATE alumno SET nombre = ?, edad= ?, carrera= ?, cuatrimestre= ? WHERE numExpediente = ?";
        try(Connection conexion = Conexion.conectar();

            PreparedStatement stm = conexion.prepareStatement(sql);){
            stm.setString(1, alumno.getNombre());
            stm.setInt(2, alumno.getEdad());
            stm.setString(3, alumno.getCarrera());
            stm.setInt(4, alumno.getCuatrimestre());
            stm.setInt(5, alumno.getNumExpediente());
            int registrosAfectados=stm.executeUpdate();

            if(registrosAfectados>0){
                System.out.println("Alumno Actualizado correctamente");
                actualizado=true;
            }
            else{
                System.out.println("No se encontro ese número de expediente");
            }

        }catch (SQLException err){
            System.out.println("Error al actualizar al alumno"+ err.getMessage());
        }
        return actualizado;
    }
}
