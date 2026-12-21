package cl.alltogether.vista;

import cl.alltogether.modelo.Usuario;

import javax.swing.*;
import java.awt.*;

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

    public void actualizarUsuario(Usuario usuario) {
        if (usuario == null) {
            return;
        }

        labelTitulo.setText("Hola, " + usuario.getNombre());
        labelRol.setText("Rol: " + usuario.getRol());

        boolean esFamiliar = "Familiar".equals(usuario.getRol());

        botonVincular.setVisible(esFamiliar);
        separadorFamiliar.setVisible(esFamiliar);
        botonCrearSolicitud.setVisible(esFamiliar);

        labelCodigo.setText(
                "Tu código para familiares: " + usuario.getCodigoVinculacion()
        );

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
