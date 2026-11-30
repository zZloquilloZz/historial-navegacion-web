import java.util.List;
import java.util.Scanner;

/** Interfaz de consola del simulador de historial de navegacion web. */
public class Main {

    public static void main(String[] args) {
        HistorialNavegacion nav = new HistorialNavegacion();
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu(nav);
            opcion = leerOpcion(sc);

            switch (opcion) {
                case 1:
                    System.out.print("URL a visitar: ");
                    try {
                        nav.visitar(sc.nextLine());
                        System.out.println("-> Visitando: " + nav.getPaginaActual());
                    } catch (IllegalArgumentException e) {
                        System.out.println("-> Error: " + e.getMessage());
                    }
                    break;
                case 2:
                    if (nav.retroceder()) {
                        System.out.println("<- Retrocediste a: " + nav.getPaginaActual());
                    } else {
                        System.out.println("-> No hay pagina anterior.");
                    }
                    break;
                case 3:
                    if (nav.avanzar()) {
                        System.out.println("-> Avanzaste a: " + nav.getPaginaActual());
                    } else {
                        System.out.println("-> No hay pagina siguiente.");
                    }
                    break;
                case 4:
                    String actual = nav.getPaginaActual();
                    System.out.println(actual == null
                            ? "-> Aun no visitaste ninguna pagina."
                            : "-> Pagina actual: " + actual);
                    break;
                case 5:
                    mostrarHistorial(nav);
                    break;
                case 6:
                    nav.limpiar();
                    System.out.println("-> Historial limpiado.");
                    break;
                case 0:
                    System.out.println("Hasta luego.");
                    break;
                default:
                    System.out.println("-> Opcion invalida.");
            }
        } while (opcion != 0);

        sc.close();
    }

    private static void mostrarMenu(HistorialNavegacion nav) {
        String actual = nav.getPaginaActual() == null ? "(ninguna)" : nav.getPaginaActual();
        System.out.println("\n===== NAVEGADOR WEB (simulador) =====");
        System.out.println("Actual: " + actual
                + "  [atras: " + nav.cantidadAtras()
                + " | adelante: " + nav.cantidadAdelante() + "]");
        System.out.println("1. Visitar pagina");
        System.out.println("2. Retroceder");
        System.out.println("3. Avanzar");
        System.out.println("4. Mostrar pagina actual");
        System.out.println("5. Mostrar historial completo");
        System.out.println("6. Limpiar historial");
        System.out.println("0. Salir");
        System.out.print("Opcion: ");
    }

    private static void mostrarHistorial(HistorialNavegacion nav) {
        List<String> visitas = nav.getRegistroVisitas();
        if (visitas.isEmpty()) {
            System.out.println("-> Historial vacio.");
            return;
        }
        System.out.println("--- Historial (orden cronologico) ---");
        for (int i = 0; i < visitas.size(); i++) {
            System.out.println((i + 1) + ". " + visitas.get(i));
        }
    }

    /** Lee un entero; si el texto no es numero devuelve -1 (opcion invalida). */
    private static int leerOpcion(Scanner sc) {
        try {
            return Integer.parseInt(sc.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
