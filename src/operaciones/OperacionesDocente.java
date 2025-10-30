package operaciones;

import dto.Docente;
import dto.Materia;

import java.util.List;

/**
 * Interface que permite definir de manera general las operaciones que se deben realizar de manera independiente
 * a la persistencia.
 * author : Vinni
 */
public interface OperacionesDocente {
    public boolean adicionar(Docente docente);
    public boolean adicionar(Docente docente, List<Materia> materias);
    public void listar();
}
