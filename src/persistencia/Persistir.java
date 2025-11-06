package persistencia;

public interface Persistir {
    public boolean almacenar(Object objeto);
    public Object recuperar();
}
