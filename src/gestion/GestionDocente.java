package gestion;

import dto.Docente;
import util.Utilidates;

import java.util.ArrayList;

public class GestionDocente implements Utilidates {
    private ArrayList<Docente> docentes = new ArrayList<>();

    public boolean adicionar(Docente docente){
        docentes.add(docente);
        return true;
    }
    public void listar(){
        for (int i = 0; i < this.docentes.size(); i++) {
            System.out.println();
        }
    }
    public boolean almacenar(Object objeto){
        return false;
    }
}
