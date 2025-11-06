package interaccion;

import dto.Docente;
import gestion.GestionDocenteArchivos;
import gestion.GestionDocenteDB;

import java.util.Scanner;

public class GestionConsola {
    private GestionDocenteArchivos gestionDocente = new GestionDocenteArchivos();
    private GestionDocenteDB gestionDocenteBD = new GestionDocenteDB();


    public void iniciar() {
        // leer 1 docente
        int opcion = 0;

        do {

            System.out.println("\n--- MENÚ PRINCIPAL ---");
            System.out.println("1. Crear Docente");
            System.out.println("2. Listar los docentes");
            System.out.println("3. Crear Materias");
            System.out.println("4. Listar las materias");
            System.out.println("5. Crear Docente BD");
            System.out.println("6. Listar Docentes BD");
            System.out.println("9. Salir");
            System.out.print("Selecciona una opcion: ");
            opcion = this.leerNumero();

            switch (opcion) {
                case 1:
                    Docente docente = this.leerDocente();
                    gestionDocente.adicionar(docente);
                    break;
                case 2:
                    gestionDocente.listar();
                    break;
                case 3:
                    System.out.println("Pendiente materias");
                    break;
                case 4:
                    System.out.println("Pendiente Listado materias");
                    break;
                case 5:
                    Docente docenteBD = this.leerDocente();
                    gestionDocenteBD.adicionar(docenteBD);
                    break;
                case 6:
                    gestionDocenteBD.listar();
                    break;
                case 9:
                    System.out.println("Saliendo de la aplicación...");
                    break;
                default:
                    System.out.println("Opción no válida. Intente de nuevo.");
            }
        } while (opcion != 9);

    }

    private Docente leerDocente() {
        Docente docente= new Docente();
        String nombre = leer("Digite nombre ");
        docente.setNombre (nombre);

        docente.setApellido(leer("Digite apellido "));

        docente.setTipoIdentificacion(leer("Digite tipo Identificacion "));

        docente.setCedula(Long.parseLong(leer("Digite cedula ")));

        docente.setCorreo(leer("Digite correo "));
        return docente;
    }

    public String leer(String mensaje){
        Scanner sc = new Scanner(System.in);
        System.out.print(mensaje+" : ");
        return sc.nextLine();

    }
    public int leerNumero(){
        Scanner sc = new Scanner(System.in);

        while (!sc.hasNextInt()) {
            System.out.println("Por favor, ingrese un número.");
            sc.next();
        }
        return sc.nextInt();

    }
}
