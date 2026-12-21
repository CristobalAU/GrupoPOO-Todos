package cl.alltogether;

import cl.alltogether.controlador.ControladorSolicitud;
import cl.alltogether.controlador.ControladorVentanas;
import cl.alltogether.modelo.Usuario;
import cl.alltogether.repositorio.Repositorio;
import cl.alltogether.servicio.Servicio;
import cl.alltogether.vista.*;

import javax.swing.*;
import java.util.Arrays;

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

        configurarEventosBienvenida();
        configurarEventosLogin();
        configurarEventosRegistro();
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

    // ===================== LOGIN =====================

    private void configurarEventosLogin() {
        vistaLogin.getBotonIngresar().addActionListener(e -> {
            char[] clave = vistaLogin.getClave();

            try {
                actual = servicio.entrar(
                        vistaLogin.getCorreo(),
                        clave
                );

                vistaLogin.limpiarCampos();
                irAInicio();

            } catch (Exception ex) {
                ventana.mostrarError(ex.getMessage());

            } finally {
                Arrays.fill(clave, '\0');
            }
        });

        vistaLogin.getBotonIrARegistro().addActionListener(
                e -> irARegistro()
        );

        vistaLogin.getBotonVolver().addActionListener(
                e -> controladorVentanas.mostrarBienvenida()
        );
    }

    // ===================== REGISTRO =====================

    private void configurarEventosRegistro() {
        vistaRegistro.getBotonCrearCuenta().addActionListener(e -> {
            char[] clave = vistaRegistro.getClave();
            char[] confirmar = vistaRegistro.getConfirmarClave();

            try {
                if (!Arrays.equals(clave, confirmar)) {
                    throw new IllegalArgumentException(
                            "Las contraseñas no coinciden."
                    );
                }

                Usuario u = servicio.registrar(
                        vistaRegistro.getNombre(),
                        vistaRegistro.getCorreo(),
                        clave,
                        vistaRegistro.getRolSeleccionado()
                );

                String mensaje = "Cuenta creada. "
                        + ("Cuidador".equals(u.rol)
                        ? "Tu código de vinculación es: " + u.codigoVinculacion
                        : "Ya puedes iniciar sesión.");

                ventana.mostrarMensaje(mensaje);
                vistaRegistro.limpiarCampos();
                irALogin();

            } catch (Exception ex) {
                ventana.mostrarError(ex.getMessage());

            } finally {
                Arrays.fill(clave, '\0');
                Arrays.fill(confirmar, '\0');
            }
        });

        vistaRegistro.getBotonVolver().addActionListener(e -> {
            vistaRegistro.limpiarCampos();
            controladorVentanas.mostrarBienvenida();
        });
    }

    // ===================== INICIO USUARIO =====================

    private void configurarEventosInicio() {
        vistaInicio.getBotonVincular().addActionListener(e -> {
            String codigo = ventana.pedirEntrada(
                    "Introduce el código de 6 dígitos del cuidador:"
            );

            if (codigo == null) {
                return;
            }

            try {
                servicio.vincular(actual, codigo);
                ventana.mostrarMensaje("Cuidador vinculado.");

            } catch (Exception ex) {
                ventana.mostrarError(ex.getMessage());
            }
        });

        vistaInicio.getBotonCrearSolicitud().addActionListener(
                e -> controladorVentanas.irANuevaSolicitud()
        );

        vistaInicio.getBotonVerSolicitudes().addActionListener(
                e -> irASolicitudes()
        );

        vistaInicio.getBotonCerrarSesion().addActionListener(e -> {
            actual = null;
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
