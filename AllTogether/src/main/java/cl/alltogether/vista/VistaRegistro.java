package cl.alltogether.vista;

import javax.swing.*;

/**
 * Vista para el registro de nuevos usuarios (Familiar o Cuidador).
 */
public class VistaRegistro extends VistaBase {

    private final JTextField campoNombre;
    private final JTextField campoCorreo;
    private final JPasswordField campoClave;
    private final JPasswordField campoConfirmar;
    private final JComboBox<String> comboRol;
    private final JButton botonCrearCuenta;
    private final JButton botonVolver;

    /**
     * Construye el formulario de creación de cuenta.
     */
    public VistaRegistro() {
        add(crearTitulo("Crear cuenta"));
        add(Box.createVerticalStrut(18));

        campoNombre = new JTextField();
        campoCorreo = new JTextField();
        campoClave = new JPasswordField();
        campoConfirmar = new JPasswordField();
        comboRol = new JComboBox<>(new String[]{"Familiar", "Cuidador"});

        agregarCampo("Nombre completo", campoNombre);
        agregarCampo("Correo electrónico", campoCorreo);
        agregarCampo("Contraseña (mínimo 8 caracteres)", campoClave);
        agregarCampo("Confirmar contraseña", campoConfirmar);
        agregarCampo("Tipo de cuenta", comboRol);

        botonCrearCuenta = crearBoton("Crear cuenta");
        botonVolver = crearBoton("Volver");

        add(botonCrearCuenta);
        add(Box.createVerticalStrut(10));
        add(botonVolver);
    }

    public String getNombre() {
        return campoNombre.getText();
    }

    public String getCorreo() {
        return campoCorreo.getText();
    }

    public char[] getClave() {
        return campoClave.getPassword();
    }

    public char[] getConfirmarClave() {
        return campoConfirmar.getPassword();
    }

    public String getRolSeleccionado() {
        return (String) comboRol.getSelectedItem();
    }

    /**
     * Limpia los campos del formulario para un nuevo registro.
     */
    public void limpiarCampos() {
        campoNombre.setText("");
        campoCorreo.setText("");
        campoClave.setText("");
        campoConfirmar.setText("");
        comboRol.setSelectedIndex(0);
    }

    public JButton getBotonCrearCuenta() {
        return botonCrearCuenta;
    }

    public JButton getBotonVolver() {
        return botonVolver;
    }
}
