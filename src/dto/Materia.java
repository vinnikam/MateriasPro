package dto;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
public class Materia {
    private int codigo;
    private String nombre;
    private int creditos;
    private int horasSemana;

}
