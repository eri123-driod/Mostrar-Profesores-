package org.example.modelo;

public class Profesor {
        private int numEmpleado;
        private String  nombre;
        private int edad;
        private String puesto;
        private String cedulaprofesional;

        private boolean registroCorrecto=false;

    private static final String[]PUESTOS_VALIDOS = {"Tutor", "Base", "dirCar"};

        public Profesor(){}

        public Profesor(int numEmpleado, String nombre, int edad, String puesto, String cedulaprofesional) {
            setNumEmpleado(numEmpleado);
            setNombre(nombre);
            setEdad(edad);
            setPuesto(puesto);
            setCedulaprofesional(cedulaprofesional);
        }

        public int getNumEmpleado() {
            return numEmpleado;
        }

        public void setNumEmpleado(int numEmpleado) {
            this.numEmpleado = numEmpleado;
        }

        public String getNombre() {
            return nombre.toUpperCase();
        }

        public void setNombre(String nombre) {
            if(nombre.isBlank() || nombre.isEmpty()){
                System.out.println("Error el nombre es requerido");
            }
            else {
                this.nombre = nombre;
            }
        }

        public int getEdad() {
            return edad;
        }

        public void setEdad(int edad) {
            if(edad>15 && edad<110){
                this.edad = edad;
            }
            else {
                System.out.println("La edad debe estar entre 16 y 109 años");
            }
        }

        public String getPuesto() {
            return  puesto.toUpperCase();
        }

        public void setPuesto(String puesto) {
            if(validarPuestos(puesto)){
                this.puesto = puesto;
            }else{
                System.out.println("Carrera no válida");
            }

        }

        public String getCedulaprofesional() {
            return cedulaprofesional;
        }

        public void setCedulaprofesional(String cedulaprofesional) {
            if(cedulaprofesional.isBlank() || cedulaprofesional.isEmpty()){
                System.out.println("Error la Cedula Profesional es requerido");
            }
            else {
                this.cedulaprofesional = cedulaprofesional;
            }

        }

        @Override
        public String toString() {
            return
                    "numEmpleado: " + numEmpleado+'\n' +
                            "nombre: " + nombre + '\n' +
                            "edad: " + edad + '\n' +
                            "puesto: " + puesto + '\n' +
                            "cedula profesional: " + cedulaprofesional+ '\n'+
                            "---------------------";

        }

        public boolean validarPuestos(String puesto){
            boolean puestoValido=false;
            for(String validar :   PUESTOS_VALIDOS){
                if(puesto.equalsIgnoreCase(validar)){
                    return true;
                }
            }

            return puestoValido;
        }
}


