package gestion;

import dto.Docente;
import dto.Materia;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import persistencia.AlmacenaArchivos;


import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
public class GestionDocente implements Serializable {
    private final String ARCHIVO_DOCENTE = "docentes.dat";
    private ArrayList<Docente> docentes;

    public GestionDocente() {
        this.docentes = this.recuperar();
        if (this.docentes == null) {
            this.docentes = new ArrayList<>();
        }
    }

    public boolean adicionar(Docente docente){
        docentes.add(docente);
        this.almacenar();
        return true;
    }
    public boolean adicionar(Docente docente, List<Materia> materias){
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
    public boolean almacenar(){
        AlmacenaArchivos utilidadArchivos = new AlmacenaArchivos(ARCHIVO_DOCENTE);
        return utilidadArchivos.almacenar(this.docentes);
    }
    private  ArrayList<Docente> recuperar(){
        AlmacenaArchivos utilidadArchivos = new AlmacenaArchivos(ARCHIVO_DOCENTE);
        return (ArrayList<Docente>)utilidadArchivos.recuperar ();
    }
}
