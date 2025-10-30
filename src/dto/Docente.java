package dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.io.Serializable;
import java.util.ArrayList;

@Getter
@Setter
@Builder
@AllArgsConstructor

public class Docente implements Serializable {
    private String nombre;
    private String apellido;
    private long cedula;
    private String correo;
    private ArrayList<Materia> materias;

    public Docente() {
        materias = new ArrayList<>();
    }


    @Override
    public String toString() {
        return "\t"+this.cedula+" \t"+ this.nombre +" \t"+this.apellido+" \t"+this.correo;
    }
}
