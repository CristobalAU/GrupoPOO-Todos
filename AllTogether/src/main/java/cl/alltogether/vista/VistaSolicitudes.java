package cl.alltogether.vista;

import cl.alltogether.modelo.Solicitud;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;
import java.util.List;

public class VistaSolicitudes extends VistaBase {

    private final DefaultTableModel modeloTabla;
    private final JTable tablaSolicitudes;
    private final JButton botonVerDetalle;
    private final JButton botonVolver;
    private List<Solicitud> listaActual = new ArrayList<>();

    public VistaSolicitudes() {
        add(crearTitulo("Solicitudes"));
        add(Box.createVerticalStrut(18));

        modeloTabla = new DefaultTableModel(
                new String[]{"ID", "Tipo", "Prioridad", "Estado", "Fecha"}, 0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };

        tablaSolicitudes = new JTable(modeloTabla);
        tablaSolicitudes.setRowHeight(27);
        tablaSolicitudes.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        add(new JScrollPane(tablaSolicitudes));
        add(Box.createVerticalStrut(10));

        botonVerDetalle = crearBoton("Ver detalle e historial");
        botonVolver = crearBoton("Volver");

        add(botonVerDetalle);
        add(Box.createVerticalStrut(10));
        add(botonVolver);
    }

    public void cargarSolicitudes(List<Solicitud> lista) {
        listaActual = lista == null
                ? new ArrayList<>()
                : new ArrayList<>(lista);

        modeloTabla.setRowCount(0);

        for (Solicitud s : listaActual) {
            modeloTabla.addRow(new Object[]{
                    s.getId(),
                    s.getTipo(),
                    s.getPrioridad(),
                    s.getEstado(),
                    s.getCreada()
            });
        }
    }

    public Solicitud obtenerSolicitudSeleccionada() {
        int fila = tablaSolicitudes.getSelectedRow();

        if (fila < 0) {
            return null;
        }

        int indiceModelo = tablaSolicitudes.convertRowIndexToModel(fila);

        if (indiceModelo < 0 || indiceModelo >= listaActual.size()) {
            return null;
        }

        return listaActual.get(indiceModelo);
    }

    public JButton getBotonVerDetalle() {
        return botonVerDetalle;
    }

    public JButton getBotonVolver() {
        return botonVolver;
    }
}
