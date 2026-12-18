package cl.alltogether.vista;

import javax.swing.*;
import java.awt.*;

/**
 * Ventana principal de la aplicación que administra las vistas mediante {@link CardLayout}.
 */
public class VentanaPrincipal extends JFrame {

    private final JPanel contenedorPaneles;
    private final CardLayout cardLayout;

    /**
     * Configura las dimensiones, título, comportamiento de cierre y contenedor de tarjetas.
     */
    public VentanaPrincipal() {
        setTitle("All Together");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 530);
        setMinimumSize(new Dimension(630, 450));
        setLocationRelativeTo(null);

        cardLayout = new CardLayout();
        contenedorPaneles = new JPanel(cardLayout);
        setContentPane(contenedorPaneles);
    }

    /**
     * Registra una vista en el contenedor asociándola a un identificador único.
     *
     * @param nombre identificador de la vista
     * @param vista panel que representa la vista
     */
    public void agregarVista(String nombre, JPanel vista) {
        contenedorPaneles.add(vista, nombre);
    }

    /**
     * Muestra la vista registrada bajo el identificador indicado.
     *
     * @param nombre identificador de la vista a mostrar
     */
    public void mostrarVista(String nombre) {
        cardLayout.show(contenedorPaneles, nombre);
    }

    /**
     * Hace visible la ventana principal en pantalla.
     */
    public void mostrarVentana() {
        setVisible(true);
    }

    /**
     * Muestra un diálogo informativo al usuario.
     *
     * @param mensaje texto del mensaje
     */
    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    /**
     * Muestra un diálogo de advertencia o error comprensible para el usuario.
     *
     * @param mensaje descripción del error o aviso
     */
    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    /**
     * Solicita un texto al usuario mediante un cuadro de diálogo.
     *
     * @param mensaje instrucción mostrada en el diálogo
     * @return texto ingresado por el usuario, o {@code null} si canceló
     */
    public String pedirEntrada(String mensaje) {
        return JOptionPane.showInputDialog(this, mensaje);
    }
}
