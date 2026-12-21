package cl.alltogether;

import cl.alltogether.controlador.ControladorUsuario;
import cl.alltogether.controlador.ControladorSolicitud;
import cl.alltogether.controlador.ControladorVentanas;
import cl.alltogether.modelo.Usuario;
import cl.alltogether.repositorio.Repositorio;
import cl.alltogether.servicio.Servicio;
import cl.alltogether.vista.*;

import javax.swing.*;

public class Main {

    private final Servicio servicio = new Servicio(new Repositorio());
    private final VentanaPrincipal ventana = new VentanaPrincipal();

    private final VistaBienvenida vistaBienvenida = new VistaBienvenida();
    private final VistaLogin vistaLogin = new VistaLogin();
    private final VistaRegistro vistaRegistro = new VistaRegistro();
    private final VistaInicioUsuario vistaInicio = new VistaInicioUsuario();
    private final VistaNuevaSolicitud vistaNuevaSolicitud = new VistaNuevaSolicitud();
    private final VistaSolicitudes vistaSolicitudes = new VistaSolicitudes();
    private final VistaDetalleSolicitud vistaDetalle = new VistaDetalleSolicitud();

    private Usuario actual;

    private ControladorUsuario controladorUsuario;
    private ControladorSolicitud controladorSolicitud;
    private ControladorVentanas controladorVentanas;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new Main().iniciar();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(
                        null,
                        e.getMessage(),
                        "Error al iniciar",
                        JOptionPane.ERROR_MESSAGE
                );
            }
        });
    }

    private void iniciar() {

        // Controlador de ventanas
        controladorVentanas = new ControladorVentanas(
                ventana,
                vistaBienvenida,
                vistaLogin,
                vistaRegistro,
                vistaInicio,
                vistaNuevaSolicitud,
                vistaSolicitudes,
                vistaDetalle
        );

        controladorVentanas.registrarVistas();

        // Controlador de usuarios
        controladorUsuario = new ControladorUsuario(
                servicio,
                ventana,
                vistaLogin,
                vistaRegistro,
                vistaInicio,
                usuario -> {
                    actual = usuario;
                    controladorUsuario.establecerUsuarioActual(usuario);
                    irAInicio();
                },
                this::irALogin,
                this::irARegistro
        );

        controladorUsuario.configurarEventos();

        // Controlador de solicitudes
        controladorSolicitud = new ControladorSolicitud(
                servicio,
                ventana,
                vistaNuevaSolicitud,
                vistaSolicitudes,
                vistaDetalle,
                () -> actual,
                this::irAInicio,
                this::irASolicitudes
        );

        controladorSolicitud.configurarEventos();

        // Eventos generales
        configurarEventosBienvenida();
        configurarEventosInicio();

        controladorVentanas.mostrarBienvenida();
        controladorVentanas.mostrarVentana();
    }

    // ===================== BIENVENIDA =====================

    private void configurarEventosBienvenida() {
        vistaBienvenida.getBotonLogin().addActionListener(
                e -> irALogin()
        );

        vistaBienvenida.getBotonRegistro().addActionListener(
                e -> irARegistro()
        );
    }

    // ===================== INICIO USUARIO =====================

    private void configurarEventosInicio() {

        vistaInicio.getBotonCrearSolicitud().addActionListener(
                e -> controladorVentanas.irANuevaSolicitud()
        );

        vistaInicio.getBotonVerSolicitudes().addActionListener(
                e -> irASolicitudes()
        );

        vistaInicio.getBotonCerrarSesion().addActionListener(e -> {
            actual = null;
            controladorUsuario.establecerUsuarioActual(null);
            controladorVentanas.mostrarBienvenida();
        });
    }

    // ===================== NAVEGACIÓN =====================

    private void irALogin() {
        controladorVentanas.irALogin();
    }

    private void irARegistro() {
        controladorVentanas.irARegistro();
    }

    private void irAInicio() {
        controladorVentanas.irAInicio(actual);
    }

    private void irASolicitudes() {
        controladorSolicitud.cargarSolicitudes();
    }
}