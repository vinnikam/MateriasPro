package dto;

import java.util.ArrayList;

public class Docente {
    private String nombre;
    private String apellido;
    private long cedula;
    private String correo;
    private ArrayList<Materia> materias;

    public Docente() {
        materias = new ArrayList<>();
    }

    public String obtenerNombre() {
        return nombre;
    }

    public void modificarNombre(String nombre) {
        this.nombre = nombre;
    }

    public String obtenerApellido() {
        return apellido;
    }

    public void modificarApellido(String apellido) {
        this.apellido = apellido;
    }

    public long obtenerCedula() {
        return cedula;
    }

    public void modificarCedula(long cedula) {
        this.cedula = cedula;
    }

    public String obtenerCorreo() {
        return correo;
    }

    public void modificarCorreo(String correo) {
        this.correo = correo;
    }

    @Override
    public String toString() {
        return "\t"+this.cedula+" \t"+ this.nombre +" \t"+this.apellido+" \t"+this.correo;
    }
}
