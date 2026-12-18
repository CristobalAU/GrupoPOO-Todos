package cl.alltogether.vista;

import cl.alltogether.modelo.Usuario;

import javax.swing.*;
import java.awt.*;

/**
 * Vista principal del usuario autenticado, adaptada dinámicamente según su rol.
 */
public class VistaInicioUsuario extends VistaBase {

    private final JLabel labelTitulo;
    private final JLabel labelRol;
    private final JLabel labelCodigo;
    private final JButton botonVincular;
    private final JButton botonCrearSolicitud;
    private final JButton botonVerSolicitudes;
    private final JButton botonCerrarSesion;
    private final Component separadorFamiliar;
    private final Component separadorCuidador;

    /**
     * Construye los controles del menú principal de usuario.
     */
    public VistaInicioUsuario() {
        labelTitulo = crearTitulo("Hola");
        add(labelTitulo);
        add(Box.createVerticalStrut(18));

        labelRol = new JLabel("Rol:");
        labelRol.setAlignmentX(Component.CENTER_ALIGNMENT);
        add(labelRol);
        add(Box.createVerticalStrut(20));

        botonVincular = crearBoton("Vincular cuidador");
        separadorFamiliar = Box.createVerticalStrut(10);
        botonCrearSolicitud = crearBoton("Crear solicitud");

        labelCodigo = new JLabel("Tu código para familiares:");
        labelCodigo.setAlignmentX(Component.CENTER_ALIGNMENT);
        separadorCuidador = Box.createVerticalStrut(12);

        botonVerSolicitudes = crearBoton("Ver solicitudes e historial");
        botonCerrarSesion = crearBoton("Cerrar sesión");

        add(botonVincular);
        add(separadorFamiliar);
        add(botonCrearSolicitud);
        add(labelCodigo);
        add(separadorCuidador);

        add(Box.createVerticalStrut(10));
        add(botonVerSolicitudes);
        add(Box.createVerticalStrut(15));
        add(botonCerrarSesion);
    }

    /**
     * Actualiza la información y controles visibles según el usuario en sesión.
     *
     * @param usuario usuario autenticado actualmente
     */
    public void actualizarUsuario(Usuario usuario) {
        if (usuario == null) {
            return;
        }
        labelTitulo.setText("Hola, " + usuario.nombre);
        labelRol.setText("Rol: " + usuario.rol);

        boolean esFamiliar = "Familiar".equals(usuario.rol);
        botonVincular.setVisible(esFamiliar);
        separadorFamiliar.setVisible(esFamiliar);
        botonCrearSolicitud.setVisible(esFamiliar);

        labelCodigo.setText("Tu código para familiares: " + usuario.codigoVinculacion);
        labelCodigo.setVisible(!esFamiliar);
        separadorCuidador.setVisible(!esFamiliar);

        revalidate();
        repaint();
    }

    public JButton getBotonVincular() {
        return botonVincular;
    }

    public JButton getBotonCrearSolicitud() {
        return botonCrearSolicitud;
    }

    public JButton getBotonVerSolicitudes() {
        return botonVerSolicitudes;
    }

    public JButton getBotonCerrarSesion() {
        return botonCerrarSesion;
    }
}
