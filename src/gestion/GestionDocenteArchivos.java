package gestion;

import dto.Docente;
import persistencia.archivos.AlmacenaArchivos;

import java.util.ArrayList;


public class GestionDocenteArchivos  {
    private ArrayList<Docente> docentes = new ArrayList<>();

    public GestionDocenteArchivos(){
        this.recuperar();
        if (this.docentes == null){
            docentes = new ArrayList<>();
        }
    }

    public boolean adicionar(Docente docente){
        docentes.add(docente);
        this.almacenar();
        return true;
    }
    public void listar(){
        System.out.println("Lista de docentes");
        System.out.println("\tTipo Identificacion\tCedula \tnombre\tApellido\tcorreo");
        for(Docente docente: this.docentes){
           System.out.println(docente);
       }
    }
    private boolean almacenar(){
        AlmacenaArchivos almacenaArchivos = new AlmacenaArchivos("docentes.abc");
        almacenaArchivos.almacenar(this.docentes);
        return true;
    }

    private void recuperar() {
        AlmacenaArchivos almacenaArchivos = new AlmacenaArchivos("docentes.abc");
        this.docentes = (ArrayList<Docente>) almacenaArchivos.recuperar();
    }
}
