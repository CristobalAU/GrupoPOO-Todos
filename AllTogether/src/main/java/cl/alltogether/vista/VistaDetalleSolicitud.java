package cl.alltogether.vista;

import cl.alltogether.modelo.Evento;
import cl.alltogether.modelo.Solicitud;

import javax.swing.*;
import java.awt.*;
import java.util.List;

/**
 * Vista que muestra el detalle de una solicitud, su historial de eventos y el control de cambio de estado.
 */
public class VistaDetalleSolicitud extends VistaBase {

    private final JLabel labelTitulo;
    private final JTextArea areaInfo;
    private final JTextArea areaHistorial;
    private final JButton botonCambiarEstado;
    private final JButton botonVolver;
    private final Component separadorEstado;

    /**
     * Construye los paneles de detalle, historial y acciones disponibles.
     */
    public VistaDetalleSolicitud() {
        labelTitulo = crearTitulo("Solicitud");
        add(labelTitulo);
        add(Box.createVerticalStrut(18));

        areaInfo = new JTextArea();
        areaInfo.setEditable(false);
        areaInfo.setLineWrap(true);
        areaInfo.setWrapStyleWord(true);
        add(new JScrollPane(areaInfo));
        add(Box.createVerticalStrut(10));

        areaHistorial = new JTextArea(6, 30);
        areaHistorial.setEditable(false);
        add(new JScrollPane(areaHistorial));
        add(Box.createVerticalStrut(10));

        botonCambiarEstado = crearBoton("Marcar como Recibida");
        separadorEstado = Box.createVerticalStrut(10);
        botonVolver = crearBoton("Volver a solicitudes");

        add(botonCambiarEstado);
        add(separadorEstado);
        add(botonVolver);
    }

    /**
     * Carga los datos de la solicitud, su historial y configura el botón de cambio de estado según el rol.
     *
     * @param solicitud solicitud a visualizar
     * @param eventos lista de eventos del historial
     * @param esCuidador {@code true} si el usuario en sesión tiene rol Cuidador
     */
    public void mostrarDetalle(Solicitud solicitud, List<Evento> eventos, boolean esCuidador) {
        if (solicitud == null) {
            return;
        }
        labelTitulo.setText("Solicitud #" + solicitud.id);
        areaInfo.setText(
                "Tipo: " + solicitud.tipo
                        + "\nDescripción: " + solicitud.descripcion
                        + "\nPrioridad: " + solicitud.prioridad
                        + "\nEstado: " + solicitud.estado
                        + "\nCreada: " + solicitud.creada
                        + "\nÚltima actualización: " + solicitud.actualizada
        );

        StringBuilder historialTexto = new StringBuilder("HISTORIAL\n");
        if (eventos != null) {
            for (Evento e : eventos) {
                historialTexto.append(e.fecha).append(" - ").append(e.accion).append("\n");
            }
        }
        areaHistorial.setText(historialTexto.toString());

        boolean puedeCambiar = esCuidador && !"Atendida".equals(solicitud.estado);
        if (puedeCambiar) {
            String siguiente = "Pendiente".equals(solicitud.estado) ? "Recibida" : "Atendida";
            botonCambiarEstado.setText("Marcar como " + siguiente);
        }
        botonCambiarEstado.setVisible(puedeCambiar);
        separadorEstado.setVisible(puedeCambiar);

        revalidate();
        repaint();
    }

    public JButton getBotonCambiarEstado() {
        return botonCambiarEstado;
    }

    public JButton getBotonVolver() {
        return botonVolver;
    }
}
