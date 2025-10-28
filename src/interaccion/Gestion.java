package interaccion;

import dto.Docente;
import gestion.GestionDocente;

import java.util.Locale;
import java.util.Scanner;

public class Gestion {
    GestionDocente gestionDocente = new GestionDocente();
    public void iniciar() {
        // leer 1 docente
        String opcion = "";

        do {
            Docente docente = this.leerDocente();
            gestionDocente.adicionar(docente);
            int a = 0;
            gestionDocente.listar();

            opcion = this.leer("¿Continuar? (S/N): ");

        } while (opcion.toUpperCase().equals("S"));

    }

    private Docente leerDocente() {
        Docente docente= new Docente();
        String nombre = leer("Digite nombre ");
        docente.modificarNombre(nombre);

        docente.modificarApellido(leer("Digite apellido "));

        docente.modificarCedula(Long.parseLong(leer("Digite cedula ")));

        docente.modificarCorreo(leer("Digite correo "));
        return docente;
    }

    public String leer(String mensaje){
        Scanner sc = new Scanner(System.in);
        System.out.print(mensaje+" : ");
        return sc.nextLine();

    }
}
