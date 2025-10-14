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

    public String modificarNombre() {
        return nombre;
    }

    public void obtenerNombre(String nombre) {
        this.nombre = nombre;
    }

    public String modificarApellido() {
        return apellido;
    }

    public void obtenerApellido(String apellido) {
        this.apellido = apellido;
    }

    public long modificarCedula() {
        return cedula;
    }

    public void obtenerCedula(long cedula) {
        this.cedula = cedula;
    }

    public String modificarCorreo() {
        return correo;
    }

    public void obtenerCorreo(String correo) {
        this.correo = correo;
    }
}
