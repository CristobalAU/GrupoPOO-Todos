package cl.alltogether.vista;

import javax.swing.*;

/**
 * Vista de inicio de sesión para usuarios registrados.
 */
public class VistaLogin extends VistaBase {

    private final JTextField campoCorreo;
    private final JPasswordField campoClave;
    private final JButton botonIngresar;
    private final JButton botonIrARegistro;
    private final JButton botonVolver;

    /**
     * Construye el formulario de inicio de sesión.
     */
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

    public String getCorreo() {
        return campoCorreo.getText();
    }

    public char[] getClave() {
        return campoClave.getPassword();
    }

    /**
     * Limpia los campos de correo y contraseña.
     */
    public void limpiarCampos() {
        campoCorreo.setText("");
        campoClave.setText("");
    }

    public JButton getBotonIngresar() {
        return botonIngresar;
    }

    public JButton getBotonIrARegistro() {
        return botonIrARegistro;
    }

    public JButton getBotonVolver() {
        return botonVolver;
    }
}
