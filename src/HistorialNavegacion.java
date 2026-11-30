import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Simula el historial de un navegador usando dos pilas:
 *  - pilaAtras:    paginas anteriores a la actual (tope = la mas reciente).
 *  - pilaAdelante: paginas a las que se puede volver a avanzar tras retroceder.
 * Ademas guarda un registro cronologico de todas las visitas (historial completo).
 */
public class HistorialNavegacion {

    private final Deque<String> pilaAtras = new ArrayDeque<>();
    private final Deque<String> pilaAdelante = new ArrayDeque<>();
    private final List<String> registroVisitas = new ArrayList<>();
    private String paginaActual = null;

    /** Visita una pagina nueva: la actual pasa a "atras" y se borra el "adelante". */
    public void visitar(String url) {
        if (url == null || url.trim().isEmpty()) {
            throw new IllegalArgumentException("La URL no puede estar vacia");
        }
        url = url.trim();
        if (paginaActual != null) {
            pilaAtras.push(paginaActual);
        }
        // Una nueva navegacion invalida el historial de "adelante"
        pilaAdelante.clear();
        paginaActual = url;
        registroVisitas.add(url);
    }

    /** Retrocede a la pagina anterior. Devuelve false si no hay a donde volver. */
    public boolean retroceder() {
        if (pilaAtras.isEmpty()) {
            return false;
        }
        pilaAdelante.push(paginaActual);
        paginaActual = pilaAtras.pop();
        return true;
    }

    /** Avanza a la pagina siguiente. Devuelve false si no hay a donde avanzar. */
    public boolean avanzar() {
        if (pilaAdelante.isEmpty()) {
            return false;
        }
        pilaAtras.push(paginaActual);
        paginaActual = pilaAdelante.pop();
        return true;
    }

    /** Pagina actual, o null si aun no se visito ninguna. */
    public String getPaginaActual() {
        return paginaActual;
    }

    /** Borra todo el historial y las pilas. */
    public void limpiar() {
        pilaAtras.clear();
        pilaAdelante.clear();
        registroVisitas.clear();
        paginaActual = null;
    }

    /** Copia del registro cronologico de todas las paginas visitadas. */
    public List<String> getRegistroVisitas() {
        return new ArrayList<>(registroVisitas);
    }

    public int cantidadAtras() {
        return pilaAtras.size();
    }

    public int cantidadAdelante() {
        return pilaAdelante.size();
    }
}
