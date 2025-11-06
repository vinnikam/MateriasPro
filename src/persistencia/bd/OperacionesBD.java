package persistencia.bd;

import java.util.List;

public interface OperacionesBD<T> {
    public boolean almacenar(T objeto) ;

    public List<T> obtenerLista();
}
