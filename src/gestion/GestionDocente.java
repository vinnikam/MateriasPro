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
        System.out.println("Lista de docentes");
        System.out.println("\tCedula \tnombre\tApellido\tcorreo");
        for(Docente docente: this.docentes){
           System.out.println(docente);
       }
    }
    public boolean almacenar(Object objeto){

        return false;
    }
}
