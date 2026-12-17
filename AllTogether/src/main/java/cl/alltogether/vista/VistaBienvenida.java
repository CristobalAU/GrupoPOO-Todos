package cl.alltogether.vista;

import javax.swing.*;

public class VistaBienvenida extends VistaBase {

    // los botones estan expuestos, para que el controlador los use después
    public JButton botonLogin;
    public JButton botonRegistro;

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
}
