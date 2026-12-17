package cl.alltogether.vista;

import javax.swing.*;

public class VistaLogin extends VistaBase {

    public JTextField campoCorreo;
    public JPasswordField campoClave;
    public JButton botonIngresar;
    public JButton botonIrARegistro;
    public JButton botonVolver;

    public VistaLogin() {
        add(crearTitulo("Iniciar sesión"));
        add(Box.createVerticalStrut(18));

        campoCorreo = new JTextField();
        campoClave = new JPasswordField();

        agregarCampo("Correo electrónico", campoCorreo);
        agregarCampo("Contraseña", campoClave);

        botonIngresar = crearBoton("Ingresar");
        botonIrARegistro = crearBoton("Crear cuenta");
        botonVolver = crearBoton("Volver");

        add(botonIngresar);
        add(Box.createVerticalStrut(12));
        add(botonIrARegistro);
        add(Box.createVerticalStrut(5));
        add(botonVolver);
    }
}