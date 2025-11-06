package gestion;

import dto.Docente;
import operaciones.OperacionesDocente;
import java.util.List;

public class GestionDocenteDB  {
    private OperacionesDocente operacionesDocente = new OperacionesDocente();
    public GestionDocenteDB() {

    }

    public boolean adicionar(Docente docente){
        operacionesDocente.adicionar(docente);
        return true;
    }
    public void listar(){
        List<Docente> listaDocentes = operacionesDocente.obtenerLista() ;
        System.out.println("Lista de docentes");
        System.out.println("\tTipo Identificacion \tCedula \tnombre\tApellido\tcorreo");
        for(Docente docente: listaDocentes){
            System.out.println(docente);
        }
    }

}
