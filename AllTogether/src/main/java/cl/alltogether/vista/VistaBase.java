package cl.alltogether.vista;

import javax.swing.*;
import java.awt.*;

/**
 * Clase base abstracta para todas las vistas (paneles) de la aplicación.
 * Define el estilo visual común y utilidades reutilizables de construcción de interfaz.
 */
public abstract class VistaBase extends JPanel {

    private static final Color COLOR_TITULO = new Color(35, 91, 164);

    /**
     * Inicializa el diseño vertical, márgenes y color de fondo del panel.
     */
    protected VistaBase() {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBorder(BorderFactory.createEmptyBorder(25, 35, 25, 35));
        setBackground(Color.WHITE);
    }

    /**
     * Crea una etiqueta de título centrada con el formato estándar de la aplicación.
     *
     * @param texto texto del título a mostrar
     * @return etiqueta configurada
     */
    protected JLabel crearTitulo(String texto) {
        JLabel etiqueta = new JLabel(texto);
        etiqueta.setFont(new Font("SansSerif", Font.BOLD, 23));
        etiqueta.setForeground(COLOR_TITULO);
        etiqueta.setAlignmentX(Component.CENTER_ALIGNMENT);
        return etiqueta;
    }

    /**
     * Crea un botón centrado con el formato estándar de la aplicación.
     *
     * @param texto texto visible del botón
     * @return botón configurado
     */
    protected JButton crearBoton(String texto) {
        JButton boton = new JButton(texto);
        boton.setFont(new Font("SansSerif", Font.PLAIN, 16));
        boton.setMaximumSize(new Dimension(380, 44));
        boton.setAlignmentX(Component.CENTER_ALIGNMENT);
        return boton;
    }

    /**
     * Agrega una etiqueta y un componente de entrada con altura y espaciado estándar.
     *
     * @param etiqueta texto descriptivo del campo
     * @param componente componente Swing a incorporar
     */
    protected void agregarCampo(String etiqueta, JComponent componente) {
        agregarCampo(etiqueta, componente, 32, 9);
    }

    /**
     * Agrega una etiqueta y un componente de entrada especificando altura máxima y espaciado inferior.
     *
     * @param etiqueta texto descriptivo del campo
     * @param componente componente Swing a incorporar
     * @param alturaMaxima altura máxima permitida en píxeles
     * @param espacioInferior separación vertical inferior en píxeles
     */
    protected void agregarCampo(String etiqueta, JComponent componente, int alturaMaxima, int espacioInferior) {
        JLabel label = new JLabel(etiqueta);
        label.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(label);
        componente.setMaximumSize(new Dimension(Integer.MAX_VALUE, alturaMaxima));
        componente.setAlignmentX(Component.LEFT_ALIGNMENT);
        add(componente);
        add(Box.createVerticalStrut(espacioInferior));
    }
}
