package cl.alltogether;

import cl.alltogether.modelo.Evento;
import cl.alltogether.modelo.Solicitud;
import cl.alltogether.modelo.Usuario;
import cl.alltogether.repositorio.Repositorio;
import cl.alltogether.servicio.Servicio;
import cl.alltogether.vista.*;

import javax.swing.*;
import java.util.Arrays;
import java.util.List;

public class Main {

    private static final String VISTA_BIENVENIDA = "BIENVENIDA";
    private static final String VISTA_LOGIN = "LOGIN";
    private static final String VISTA_REGISTRO = "REGISTRO";
    private static final String VISTA_INICIO = "INICIO";
    private static final String VISTA_NUEVA_SOLICITUD = "NUEVA_SOLICITUD";
    private static final String VISTA_SOLICITUDES = "SOLICITUDES";
    private static final String VISTA_DETALLE = "DETALLE";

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
    private Solicitud solicitudSeleccionada;

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            try {
                new Main().iniciar();
            } catch (Exception e) {
                JOptionPane.showMessageDialog(null, e.getMessage(), "Error al iniciar", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private void iniciar() {
        registrarVistas();
        configurarEventosBienvenida();
        configurarEventosLogin();
        configurarEventosRegistro();
        configurarEventosInicio();
        configurarEventosNuevaSolicitud();
        configurarEventosSolicitudes();
        configurarEventosDetalle();

        ventana.mostrarVista(VISTA_BIENVENIDA);
        ventana.mostrarVentana();
    }

    private void registrarVistas() {
        ventana.agregarVista(VISTA_BIENVENIDA, vistaBienvenida);
        ventana.agregarVista(VISTA_LOGIN, vistaLogin);
        ventana.agregarVista(VISTA_REGISTRO, vistaRegistro);
        ventana.agregarVista(VISTA_INICIO, vistaInicio);
        ventana.agregarVista(VISTA_NUEVA_SOLICITUD, vistaNuevaSolicitud);
        ventana.agregarVista(VISTA_SOLICITUDES, vistaSolicitudes);
        ventana.agregarVista(VISTA_DETALLE, vistaDetalle);
    }

    // ===================== BIENVENIDA =====================

    private void configurarEventosBienvenida() {
        vistaBienvenida.getBotonLogin().addActionListener(e -> irALogin());
        vistaBienvenida.getBotonRegistro().addActionListener(e -> irARegistro());
    }

    // ===================== LOGIN =====================

    private void configurarEventosLogin() {
        vistaLogin.getBotonIngresar().addActionListener(e -> {
            char[] clave = vistaLogin.getClave();
            try {
                actual = servicio.entrar(vistaLogin.getCorreo(), clave);
                vistaLogin.limpiarCampos();
                irAInicio();
            } catch (Exception ex) {
                ventana.mostrarError(ex.getMessage());
            } finally {
                Arrays.fill(clave, '\0');
            }
        });

        vistaLogin.getBotonIrARegistro().addActionListener(e -> irARegistro());
        vistaLogin.getBotonVolver().addActionListener(e -> ventana.mostrarVista(VISTA_BIENVENIDA));
    }

    // ===================== REGISTRO =====================

    private void configurarEventosRegistro() {
        vistaRegistro.getBotonCrearCuenta().addActionListener(e -> {
            char[] clave = vistaRegistro.getClave();
            char[] confirmar = vistaRegistro.getConfirmarClave();
            try {
                if (!Arrays.equals(clave, confirmar)) {
                    throw new IllegalArgumentException("Las contraseñas no coinciden.");
                }
                Usuario u = servicio.registrar(
                        vistaRegistro.getNombre(),
                        vistaRegistro.getCorreo(),
                        clave,
                        vistaRegistro.getRolSeleccionado()
                );
                String mensaje = "Cuenta creada. " + ("Cuidador".equals(u.rol)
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
            ventana.mostrarVista(VISTA_BIENVENIDA);
        });
    }

    // ===================== INICIO USUARIO =====================

    private void configurarEventosInicio() {
        vistaInicio.getBotonVincular().addActionListener(e -> {
            String codigo = ventana.pedirEntrada("Introduce el código de 6 dígitos del cuidador:");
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

        vistaInicio.getBotonCrearSolicitud().addActionListener(e -> {
            vistaNuevaSolicitud.limpiarCampos();
            ventana.mostrarVista(VISTA_NUEVA_SOLICITUD);
        });

        vistaInicio.getBotonVerSolicitudes().addActionListener(e -> irASolicitudes());

        vistaInicio.getBotonCerrarSesion().addActionListener(e -> {
            actual = null;
            ventana.mostrarVista(VISTA_BIENVENIDA);
        });
    }

    // ===================== NUEVA SOLICITUD =====================

    private void configurarEventosNuevaSolicitud() {
        vistaNuevaSolicitud.getBotonEnviar().addActionListener(e -> {
            try {
                servicio.crear(
                        actual,
                        vistaNuevaSolicitud.getTipoSeleccionado(),
                        vistaNuevaSolicitud.getDescripcion(),
                        vistaNuevaSolicitud.getPrioridadSeleccionada()
                );
                ventana.mostrarMensaje("Solicitud creada.");
                vistaNuevaSolicitud.limpiarCampos();
                irAInicio();
            } catch (Exception ex) {
                ventana.mostrarError(ex.getMessage());
            }
        });

        vistaNuevaSolicitud.getBotonVolver().addActionListener(e -> irAInicio());
    }

    // ===================== LISTADO DE SOLICITUDES =====================

    private void configurarEventosSolicitudes() {
        vistaSolicitudes.getBotonVerDetalle().addActionListener(e -> {
            Solicitud seleccionada = vistaSolicitudes.obtenerSolicitudSeleccionada();
            if (seleccionada == null) {
                ventana.mostrarMensaje("Selecciona una solicitud.");
                return;
            }
            mostrarDetalle(seleccionada);
        });

        vistaSolicitudes.getBotonVolver().addActionListener(e -> irAInicio());
    }

    // ===================== DETALLE DE SOLICITUD =====================

    private void configurarEventosDetalle() {
        vistaDetalle.getBotonCambiarEstado().addActionListener(e -> {
            if (solicitudSeleccionada == null || actual == null) {
                return;
            }
            String siguiente = "Pendiente".equals(solicitudSeleccionada.estado) ? "Recibida" : "Atendida";
            try {
                servicio.cambiarEstado(actual, solicitudSeleccionada, siguiente);
                mostrarDetalle(solicitudSeleccionada);
            } catch (Exception ex) {
                ventana.mostrarError(ex.getMessage());
            }
        });

        vistaDetalle.getBotonVolver().addActionListener(e -> irASolicitudes());
    }

    // ===================== NAVEGACIÓN Y APOYO =====================

    private void irALogin() {
        vistaLogin.limpiarCampos();
        ventana.mostrarVista(VISTA_LOGIN);
    }

    private void irARegistro() {
        vistaRegistro.limpiarCampos();
        ventana.mostrarVista(VISTA_REGISTRO);
    }

    private void irAInicio() {
        vistaInicio.actualizarUsuario(actual);
        ventana.mostrarVista(VISTA_INICIO);
    }

    private void irASolicitudes() {
        List<Solicitud> visibles = servicio.visibles(actual);
        vistaSolicitudes.cargarSolicitudes(visibles);
        ventana.mostrarVista(VISTA_SOLICITUDES);
    }

    private void mostrarDetalle(Solicitud solicitud) {
        solicitudSeleccionada = solicitud;
        List<Evento> eventos = servicio.historial(actual, solicitud);
        boolean esCuidador = "Cuidador".equals(actual.rol);
        vistaDetalle.mostrarDetalle(solicitud, eventos, esCuidador);
        ventana.mostrarVista(VISTA_DETALLE);
    }
}
