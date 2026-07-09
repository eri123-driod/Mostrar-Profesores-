package org.example.vista;

import org.example.dao.AlumnoDAO;
import org.example.dao.ProfesorDAO;
import org.example.modelo.Alumno;
import org.example.modelo.Profesor;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.ArrayList;

public class Menu {

     static BufferedReader leer = new BufferedReader(new InputStreamReader(System.in));
     static AlumnoDAO alumnoDAO = new AlumnoDAO();
    static Alumno alumno = new Alumno();

    public static void inscribir() throws IOException{
        System.out.println("Numero expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.println("Nombre: ");
        alumno.setNombre(leer.readLine());
        System.out.println("Edad: ");
        alumno.setEdad(Integer.parseInt(leer.readLine()));
        System.out.println("Carrera: (Ti, QUi, Mec, Mkt)");
        alumno.setCarrera(leer.readLine());
        System.out.println("Cuatrimestre: ");
        alumno.setCuatrimestre(Integer.parseInt(leer.readLine()));
        alumnoDAO.nuevoAlumno(alumno);

    }

    public static void   mostrar(){
        ArrayList<Alumno> alumnos = alumnoDAO.extraerAlumnos();
        System.out.println("---------Lista de alumnos inscritos---------");
        for(Alumno alumno: alumnos){
            System.out.println(alumno);//manda llamar al toString
        }

    }
    public static void modificar()throws IOException{
        System.out.println("Modificar alumno por número de expediente");
        System.out.print("Número de expediente: ");
        alumno.setNumExpediente(Integer.parseInt(leer.readLine()));
        System.out.print("Nombre: ");
        alumno.setNombre(leer.readLine());
        System.out.print("Edad: ");
        alumno.setEdad(Integer.parseInt(leer.readLine()));
        System.out.print("Carra: (Ti, QUi, Mec, Mkt)");
        alumno.setCarrera(leer.readLine());
        System.out.print("Cuatrimestre: ");
        alumno.setCuatrimestre(Integer.parseInt(leer.readLine()));
        alumnoDAO.actualizarAlumno(alumno);
    }
    public  static void borrar(){

    }
    public static void buscar(){

    }
    //--------------------------------------------------------------------------

    static ProfesorDAO profesorDAO = new ProfesorDAO();
    static Profesor profesor = new Profesor();

    public static void inscribirProfesor() throws IOException{

        System.out.println("Numero empleado: ");
        profesor.setNumEmpleado(Integer.parseInt(leer.readLine()));
        System.out.println("Nombre: ");
        profesor.setNombre(leer.readLine());
        System.out.println("Edad: ");
        profesor.setEdad(Integer.parseInt(leer.readLine()));
        System.out.println("Puesto:(Tutor, Base, DirCar)");
        profesor.setPuesto(leer.readLine());
        System.out.println("CedulaProfesional: ");
        profesor.setCedulaprofesional(leer.readLine());
        profesorDAO.nuevoProfesor(profesor);

    }
    public static void mostrarProfesores(){
        ArrayList<Profesor> profesores = profesorDAO.extraerProfesores();

        System.out.println("---------Lista de profesores registrados---------");
        for(Profesor profesor: profesores){
            System.out.println(profesor);
        }
    }

    public static void   menu() throws IOException {
        int salir=0;
        while (salir!=8)
        {
            System.out.println("1. Inscribir nuevo alumno");
            System.out.println("2. Mostrar todos los alumnos");
            System.out.println("3. Modificar un alumno");
            System.out.println("4. Borrar un alumno");
            System.out.println("5. Buscar un alumno");
            System.out.println("------------------------");
            System.out.println("6. Inscribir nuevo profesor");
            System.out.println("7. Mostrar todos los profesores");
            System.out.println("8. Salir");
            salir= Integer.parseInt(leer.readLine());

            switch (salir){
                case 1: inscribir(); break;
                case 2: mostrar(); break;
                case 3: modificar(); break;
                case 4: borrar(); break;
                case 5: buscar(); break;
                case 6: inscribirProfesor(); break;
                case 7: mostrarProfesores(); break;
                case 8:
                    System.out.println("Adios");
                    break;
                default:
                    System.out.println("Opcion no valida");
                    break;
            }
        }
    }
}
