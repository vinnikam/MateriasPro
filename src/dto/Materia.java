package dto;

public class Materia {
    private int codigo;
    private String nombre;
    private int creditos;
    private int horasSemana;

    public int modificarCodigo() {
        return codigo;
    }

    public void modificarCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String modificarNombre() {
        return nombre;
    }

    public void modificarNombre(String nombre) {
        this.nombre = nombre;
    }

    public int obtenerCreditos() {
        return creditos;
    }

    public void obtenerCreditos(int creditos) {
        this.creditos = creditos;
    }

    public int obtenerHorasSemana() {
        return horasSemana;
    }

    public void obtenerHorasSemana(int horasSemana) {
        this.horasSemana = horasSemana;
    }
}
