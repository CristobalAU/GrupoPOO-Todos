package cl.alltogether.vista;

import javax.swing.*;

/**
 * Vista para que un usuario Familiar cree una nueva solicitud de ayuda.
 */
public class VistaNuevaSolicitud extends VistaBase {

    private final JComboBox<String> comboTipo;
    private final JTextArea areaDescripcion;
    private final JComboBox<String> comboPrioridad;
    private final JButton botonEnviar;
    private final JButton botonVolver;

    /**
     * Construye el formulario de creación de solicitudes.
     */
    public VistaNuevaSolicitud() {
        add(crearTitulo("Nueva solicitud"));
        add(Box.createVerticalStrut(18));

        comboTipo = new JComboBox<>(new String[]{"Compras", "Medicamentos", "Transporte", "Compañía", "Otros"});
        areaDescripcion = new JTextArea(5, 35);
        areaDescripcion.setLineWrap(true);
        areaDescripcion.setWrapStyleWord(true);
        comboPrioridad = new JComboBox<>(new String[]{"Baja", "Media", "Alta"});

        agregarCampo("Tipo de ayuda", comboTipo);
        agregarCampo("Descripción", new JScrollPane(areaDescripcion), 130, 12);
        agregarCampo("Prioridad", comboPrioridad);

        botonEnviar = crearBoton("Enviar solicitud");
        botonVolver = crearBoton("Volver");

        add(botonEnviar);
        add(Box.createVerticalStrut(10));
        add(botonVolver);
    }

    public String getTipoSeleccionado() {
        return (String) comboTipo.getSelectedItem();
    }

    public String getDescripcion() {
        return areaDescripcion.getText();
    }

    public String getPrioridadSeleccionada() {
        return (String) comboPrioridad.getSelectedItem();
    }

    /**
     * Limpia los campos del formulario de nueva solicitud.
     */
    public void limpiarCampos() {
        comboTipo.setSelectedIndex(0);
        areaDescripcion.setText("");
        comboPrioridad.setSelectedIndex(0);
    }

    public JButton getBotonEnviar() {
        return botonEnviar;
    }

    public JButton getBotonVolver() {
        return botonVolver;
    }
}
