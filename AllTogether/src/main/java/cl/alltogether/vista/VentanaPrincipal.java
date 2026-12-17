package cl.alltogether.vista;

import javax.swing.*;
import java.awt.*;

public class VentanaPrincipal extends JFrame {
    private JPanel contenedorPaneles;
    private CardLayout cardLayout;

    public VentanaPrincipal() {
        setTitle("All Together");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(750, 530);
        setMinimumSize(new Dimension(630, 450));
        setLocationRelativeTo(null);

        // Configuramos el CardLayout
        cardLayout = new CardLayout();
        contenedorPaneles = new JPanel(cardLayout);

        // Aquí agregaremos las vistas más adelante
        setContentPane(contenedorPaneles);
    }

    // Método para agregar una vista al mazo de cartas
    public void agregarVista(String nombre, JPanel vista) {
        contenedorPaneles.add(vista, nombre);
    }

    // Método para mostrar una vista específica por su nombre
    public void mostrarVista(String nombre) {
        cardLayout.show(contenedorPaneles, nombre);
    }
}