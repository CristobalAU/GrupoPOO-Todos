
package cl.alltogether.controlador;

import cl.alltogether.modelo.Evento;
import cl.alltogether.modelo.Solicitud;
import cl.alltogether.modelo.Usuario;
import cl.alltogether.servicio.Servicio;
import cl.alltogether.vista.VentanaPrincipal;
import cl.alltogether.vista.VistaNuevaSolicitud;
import cl.alltogether.vista.VistaSolicitudes;
import cl.alltogether.vista.VistaDetalleSolicitud;

import java.util.List;
import java.util.function.Supplier;

public class ControladorSolicitud {

    private final Servicio servicio;
    private final VentanaPrincipal ventana;

    private final VistaNuevaSolicitud vistaNuevaSolicitud;
    private final VistaSolicitudes vistaSolicitudes;
    private final VistaDetalleSolicitud vistaDetalle;

    private final Supplier<Usuario> obtenerUsuarioActual;
    private final Runnable irAInicio;
    private final Runnable irASolicitudes;

    private Solicitud solicitudSeleccionada;

    public ControladorSolicitud(
            Servicio servicio,
            VentanaPrincipal ventana,
            VistaNuevaSolicitud vistaNuevaSolicitud,
            VistaSolicitudes vistaSolicitudes,
            VistaDetalleSolicitud vistaDetalle,
            Supplier<Usuario> obtenerUsuarioActual,
            Runnable irAInicio,
            Runnable irASolicitudes
    ) {
        this.servicio = servicio;
        this.ventana = ventana;
        this.vistaNuevaSolicitud = vistaNuevaSolicitud;
        this.vistaSolicitudes = vistaSolicitudes;
        this.vistaDetalle = vistaDetalle;
        this.obtenerUsuarioActual = obtenerUsuarioActual;
        this.irAInicio = irAInicio;
        this.irASolicitudes = irASolicitudes;
    }

    public void configurarEventos() {
        configurarNuevaSolicitud();
        configurarListadoSolicitudes();
        configurarDetalleSolicitud();
    }

    private void configurarNuevaSolicitud() {
        vistaNuevaSolicitud.getBotonEnviar().addActionListener(e -> {
            Usuario actual = obtenerUsuarioActual.get();

            if (actual == null) {
                return;
            }

            try {
                servicio.crear(
                        actual,
                        vistaNuevaSolicitud.getTipoSeleccionado(),
                        vistaNuevaSolicitud.getDescripcion(),
                        vistaNuevaSolicitud.getPrioridadSeleccionada()
                );

                ventana.mostrarMensaje("Solicitud creada.");
                vistaNuevaSolicitud.limpiarCampos();
                irAInicio.run();

            } catch (Exception ex) {
                ventana.mostrarError(ex.getMessage());
            }
        });

        vistaNuevaSolicitud.getBotonVolver().addActionListener(
                e -> irAInicio.run()
        );
    }

    private void configurarListadoSolicitudes() {
        vistaSolicitudes.getBotonVerDetalle().addActionListener(e -> {
            Solicitud seleccionada =
                    vistaSolicitudes.obtenerSolicitudSeleccionada();

            if (seleccionada == null) {
                ventana.mostrarMensaje("Selecciona una solicitud.");
                return;
            }

            mostrarDetalle(seleccionada);
        });

        vistaSolicitudes.getBotonVolver().addActionListener(
                e -> irAInicio.run()
        );
    }

    private void configurarDetalleSolicitud() {
        vistaDetalle.getBotonCambiarEstado().addActionListener(e -> {
            Usuario actual = obtenerUsuarioActual.get();

            if (solicitudSeleccionada == null || actual == null) {
                return;
            }

            String siguiente =
                    "Pendiente".equals(solicitudSeleccionada.getEstado())
                            ? "Recibida"
                            : "Atendida";

            try {
                servicio.cambiarEstado(
                        actual,
                        solicitudSeleccionada,
                        siguiente
                );

                mostrarDetalle(solicitudSeleccionada);

            } catch (Exception ex) {
                ventana.mostrarError(ex.getMessage());
            }
        });

        vistaDetalle.getBotonVolver().addActionListener(
                e -> irASolicitudes.run()
        );
    }

    private void mostrarDetalle(Solicitud solicitud) {
        Usuario actual = obtenerUsuarioActual.get();

        if (actual == null) {
            return;
        }

        solicitudSeleccionada = solicitud;

        List<Evento> eventos = servicio.historial(actual, solicitud);

        boolean esCuidador = "Cuidador".equals(actual.getRol());

        vistaDetalle.mostrarDetalle(
                solicitud,
                eventos,
                esCuidador
        );

        ventana.mostrarVista("DETALLE");
    }

    public void cargarSolicitudes() {
        Usuario actual = obtenerUsuarioActual.get();

        if (actual == null) {
            return;
        }

        try {
            List<Solicitud> visibles = servicio.visibles(actual);

            vistaSolicitudes.cargarSolicitudes(visibles);
            ventana.mostrarVista("SOLICITUDES");

        } catch (Exception ex) {
            ventana.mostrarError(ex.getMessage());
        }
    }
}
