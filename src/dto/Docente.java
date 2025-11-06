package dto;

import lombok.*;

import java.io.Serializable;
import java.util.ArrayList;

@Setter
@Getter
@Builder
@AllArgsConstructor
public class Docente implements Serializable {
    private String nombre;
    private String apellido;
    private long cedula;
    private String correo;
    private String tipoIdentificacion;

    private ArrayList<Materia> materias;

    public Docente() {
        materias = new ArrayList<>();
    }

   /* public Docente(String nombre, String apellido, long cedula, String correo, ArrayList<Materia> materias) {
        this.nombre = nombre;
        this.apellido = apellido;
        this.cedula = cedula;
        this.correo = correo;
        this.materias = materias;
    }*/

    @Override
    public String toString() {
        return "\t"+this.tipoIdentificacion+"\t"+this.cedula+" \t"+ this.nombre +" \t"+this.apellido+" \t"+this.correo;
    }
}
