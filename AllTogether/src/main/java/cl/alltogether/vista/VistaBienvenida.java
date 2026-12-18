package cl.alltogether.vista;

import javax.swing.*;

/**
 * Vista inicial de bienvenida con acceso a inicio de sesión y registro.
 */
public class VistaBienvenida extends VistaBase {

    private final JButton botonLogin;
    private final JButton botonRegistro;

    /**
     * Construye los controles de la pantalla de bienvenida.
     */
    public VistaBienvenida() {
        add(Box.createVerticalGlue());
        add(crearTitulo("ALL TOGETHER"));
        add(Box.createVerticalStrut(18));

        botonLogin = crearBoton("Iniciar sesión");
        botonRegistro = crearBoton("Registrarse");

        add(botonLogin);
        add(Box.createVerticalStrut(12));
        add(botonRegistro);
        add(Box.createVerticalGlue());
    }

    public JButton getBotonLogin() {
        return botonLogin;
    }

    public JButton getBotonRegistro() {
        return botonRegistro;
    }
}
