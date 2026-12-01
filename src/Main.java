import javax.swing.SwingUtilities;

/** Punto de entrada: abre la interfaz grafica del simulador de historial web. */
public class Main {

    public static void main(String[] args) {
        // Swing debe crearse en el hilo de eventos
        SwingUtilities.invokeLater(() -> new VentanaHistorial().setVisible(true));
    }
}
