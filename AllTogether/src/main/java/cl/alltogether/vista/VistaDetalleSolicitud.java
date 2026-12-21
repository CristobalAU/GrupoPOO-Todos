package cl.alltogether.vista;

import cl.alltogether.modelo.Evento;
import cl.alltogether.modelo.Solicitud;

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class VistaDetalleSolicitud extends VistaBase {

    private final JLabel labelTitulo;
    private final JTextArea areaInfo;
    private final JTextArea areaHistorial;
    private final JButton botonCambiarEstado;
    private final JButton botonVolver;
    private final Component separadorEstado;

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

    public void mostrarDetalle(
            Solicitud solicitud,
            List<Evento> eventos,
            boolean esCuidador
    ) {
        if (solicitud == null) {
            return;
        }

        labelTitulo.setText("Solicitud #" + solicitud.getId());

        areaInfo.setText(
                "Tipo: " + solicitud.getTipo()
                        + "\nDescripción: " + solicitud.getDescripcion()
                        + "\nPrioridad: " + solicitud.getPrioridad()
                        + "\nEstado: " + solicitud.getEstado()
                        + "\nCreada: " + solicitud.getCreada()
                        + "\nÚltima actualización: " + solicitud.getActualizada()
        );

        StringBuilder historialTexto = new StringBuilder("HISTORIAL\n");

        if (eventos != null) {
            for (Evento e : eventos) {
                historialTexto.append(e.getFecha())
                        .append(" - ")
                        .append(e.getAccion())
                        .append("\n");
            }
        }

        areaHistorial.setText(historialTexto.toString());

        boolean puedeCambiar = esCuidador
                && !"Atendida".equals(solicitud.getEstado());

        if (puedeCambiar) {
            String siguiente = "Pendiente".equals(solicitud.getEstado())
                    ? "Recibida"
                    : "Atendida";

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
