package persistencia.archivos;

public interface OperacionesArch {
    public boolean almacenar(Object objeto);
    public Object recuperar();
}
