import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.DefaultListModel;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JList;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;

/** Interfaz grafica (Swing) del simulador de historial de navegacion web. */
public class VentanaHistorial extends JFrame {

    private final HistorialNavegacion nav = new HistorialNavegacion();

    private final JButton btnAtras = new JButton("← Atras");
    private final JButton btnAdelante = new JButton("Adelante →");
    private final JTextField txtUrl = new JTextField();
    private final JButton btnIr = new JButton("Visitar");
    private final JLabel lblActual = new JLabel();
    private final DefaultListModel<String> modeloHistorial = new DefaultListModel<>();
    private final JList<String> listaHistorial = new JList<>(modeloHistorial);
    private final JButton btnLimpiar = new JButton("Limpiar historial");
    private final JLabel lblEstado = new JLabel(" ");

    public VentanaHistorial() {
        super("Simulador de historial de navegacion web - Grupo 6");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(8, 8));
        ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        add(crearBarraSuperior(), BorderLayout.NORTH);
        add(crearCentro(), BorderLayout.CENTER);
        add(crearPie(), BorderLayout.SOUTH);

        // Acciones
        btnIr.addActionListener(e -> visitar());
        txtUrl.addActionListener(e -> visitar());   // Enter tambien visita
        btnAtras.addActionListener(e -> retroceder());
        btnAdelante.addActionListener(e -> avanzar());
        btnLimpiar.addActionListener(e -> limpiar());

        refrescar();
        setMinimumSize(new Dimension(560, 420));
        pack();
        setLocationRelativeTo(null);
    }

    private JPanel crearBarraSuperior() {
        JPanel barra = new JPanel(new BorderLayout(6, 0));
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.LEFT, 4, 0));
        botones.add(btnAtras);
        botones.add(btnAdelante);
        barra.add(botones, BorderLayout.WEST);
        barra.add(txtUrl, BorderLayout.CENTER);
        barra.add(btnIr, BorderLayout.EAST);
        return barra;
    }

    private JPanel crearCentro() {
        JPanel centro = new JPanel(new BorderLayout(6, 6));

        lblActual.setFont(lblActual.getFont().deriveFont(Font.BOLD, 15f));
        lblActual.setBorder(BorderFactory.createTitledBorder("Pagina actual"));
        centro.add(lblActual, BorderLayout.NORTH);

        listaHistorial.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(listaHistorial);
        scroll.setBorder(BorderFactory.createTitledBorder("Historial completo (orden cronologico)"));
        scroll.setPreferredSize(new Dimension(520, 220));
        centro.add(scroll, BorderLayout.CENTER);
        return centro;
    }

    private JPanel crearPie() {
        JPanel pie = new JPanel(new BorderLayout(6, 0));
        pie.add(lblEstado, BorderLayout.CENTER);
        pie.add(btnLimpiar, BorderLayout.EAST);
        return pie;
    }

    // ---------- Acciones ----------

    private void visitar() {
        try {
            nav.visitar(txtUrl.getText());
            txtUrl.setText("");
            mostrarEstado("Visitando: " + nav.getPaginaActual(), false);
        } catch (IllegalArgumentException ex) {
            mostrarEstado(ex.getMessage(), true);
        }
        refrescar();
        txtUrl.requestFocusInWindow();
    }

    private void retroceder() {
        if (nav.retroceder()) {
            mostrarEstado("Retrocediste a: " + nav.getPaginaActual(), false);
        } else {
            mostrarEstado("No hay pagina anterior.", true);
        }
        refrescar();
    }

    private void avanzar() {
        if (nav.avanzar()) {
            mostrarEstado("Avanzaste a: " + nav.getPaginaActual(), false);
        } else {
            mostrarEstado("No hay pagina siguiente.", true);
        }
        refrescar();
    }

    private void limpiar() {
        nav.limpiar();
        mostrarEstado("Historial limpiado.", false);
        refrescar();
    }

    // ---------- Vista ----------

    /** Sincroniza todos los componentes con el estado actual de las pilas. */
    private void refrescar() {
        String actual = nav.getPaginaActual();
        lblActual.setText(actual == null ? "(aun no visitaste ninguna pagina)" : actual);

        btnAtras.setEnabled(nav.cantidadAtras() > 0);
        btnAdelante.setEnabled(nav.cantidadAdelante() > 0);
        btnAtras.setToolTipText("Paginas atras: " + nav.cantidadAtras());
        btnAdelante.setToolTipText("Paginas adelante: " + nav.cantidadAdelante());

        modeloHistorial.clear();
        List<String> visitas = nav.getRegistroVisitas();
        for (int i = 0; i < visitas.size(); i++) {
            modeloHistorial.addElement((i + 1) + ". " + visitas.get(i));
        }
        btnLimpiar.setEnabled(!visitas.isEmpty());
    }

    private void mostrarEstado(String mensaje, boolean error) {
        lblEstado.setForeground(error ? new Color(0xB00020) : new Color(0x1B5E20));
        lblEstado.setText(mensaje);
    }
}
