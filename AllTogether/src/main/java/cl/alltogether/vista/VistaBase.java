package cl.alltogether.vista;

import javax.swing.*;
import java.awt.*;

// Esta clase extiende de JPanel. Todas nuestras vistas heredarán de esta clase abstrapta
public class VistaBase extends JPanel {
    protected final Color azul = new Color(35, 91, 164);

    public VistaBase() {
        // Configuramos el panel principal
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));
        setBackground(Color.WHITE);
    }

    // Métodos de utilidad heredables
    protected JLabel crearTitulo(String texto) {
        JLabel l = new JLabel(texto);
        l.setFont(new Font("SansSerif", Font.BOLD, 23));
        l.setForeground(azul);
        l.setAlignmentX(Component.CENTER_ALIGNMENT);
        return l;
    }

    protected JButton crearBoton(String texto) {
        JButton b = new JButton(texto);
        b.setFont(new Font("SansSerif", Font.PLAIN, 16));
        b.setMaximumSize(new Dimension(380, 44));
        b.setAlignmentX(Component.CENTER_ALIGNMENT);
        return b;
    }

    protected void agregarCampo(String etiqueta, JComponent componente) {
        JLabel l = new JLabel(etiqueta);
        l.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(l);
        componente.setMaximumSize(new Dimension(Integer.MAX_VALUE, 32));
        componente.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(componente);
        add(Box.createVerticalStrut(9));
    }
}
