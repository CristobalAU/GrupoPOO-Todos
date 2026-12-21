package cl.alltogether.controlador;

import cl.alltogether.modelo.Usuario;
import cl.alltogether.vista.*;

public class ControladorVentanas {

    private static final String VISTA_BIENVENIDA = "BIENVENIDA";
    private static final String VISTA_LOGIN = "LOGIN";
    private static final String VISTA_REGISTRO = "REGISTRO";
    private static final String VISTA_INICIO = "INICIO";
    private static final String VISTA_NUEVA_SOLICITUD = "NUEVA_SOLICITUD";
    private static final String VISTA_SOLICITUDES = "SOLICITUDES";
    private static final String VISTA_DETALLE = "DETALLE";

    private final VentanaPrincipal ventana;

    private final VistaBienvenida vistaBienvenida;
    private final VistaLogin vistaLogin;
    private final VistaRegistro vistaRegistro;
    private final VistaInicioUsuario vistaInicio;
    private final VistaNuevaSolicitud vistaNuevaSolicitud;
    private final VistaSolicitudes vistaSolicitudes;
    private final VistaDetalleSolicitud vistaDetalle;

    public ControladorVentanas(
            VentanaPrincipal ventana,
            VistaBienvenida vistaBienvenida,
            VistaLogin vistaLogin,
            VistaRegistro vistaRegistro,
            VistaInicioUsuario vistaInicio,
            VistaNuevaSolicitud vistaNuevaSolicitud,
            VistaSolicitudes vistaSolicitudes,
            VistaDetalleSolicitud vistaDetalle) {

        this.ventana = ventana;
        this.vistaBienvenida = vistaBienvenida;
        this.vistaLogin = vistaLogin;
        this.vistaRegistro = vistaRegistro;
        this.vistaInicio = vistaInicio;
        this.vistaNuevaSolicitud = vistaNuevaSolicitud;
        this.vistaSolicitudes = vistaSolicitudes;
        this.vistaDetalle = vistaDetalle;
    }

    public void registrarVistas() {
        ventana.agregarVista(VISTA_BIENVENIDA, vistaBienvenida);
        ventana.agregarVista(VISTA_LOGIN, vistaLogin);
        ventana.agregarVista(VISTA_REGISTRO, vistaRegistro);
        ventana.agregarVista(VISTA_INICIO, vistaInicio);
        ventana.agregarVista(VISTA_NUEVA_SOLICITUD, vistaNuevaSolicitud);
        ventana.agregarVista(VISTA_SOLICITUDES, vistaSolicitudes);
        ventana.agregarVista(VISTA_DETALLE, vistaDetalle);
    }

    public void mostrarBienvenida() {
        ventana.mostrarVista(VISTA_BIENVENIDA);
    }

    public void irALogin() {
        vistaLogin.limpiarCampos();
        ventana.mostrarVista(VISTA_LOGIN);
    }

    public void irARegistro() {
        vistaRegistro.limpiarCampos();
        ventana.mostrarVista(VISTA_REGISTRO);
    }

    public void irAInicio(Usuario usuario) {
        vistaInicio.actualizarUsuario(usuario);
        ventana.mostrarVista(VISTA_INICIO);
    }

    public void irANuevaSolicitud() {
        vistaNuevaSolicitud.limpiarCampos();
        ventana.mostrarVista(VISTA_NUEVA_SOLICITUD);
    }

    public void mostrarSolicitudes() {
        ventana.mostrarVista(VISTA_SOLICITUDES);
    }

    public void mostrarDetalle() {
        ventana.mostrarVista(VISTA_DETALLE);
    }

    public void mostrarVentana() {
        ventana.mostrarVentana();
    }
}