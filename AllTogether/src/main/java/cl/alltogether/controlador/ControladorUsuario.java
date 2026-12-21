package cl.alltogether.controlador;

import cl.alltogether.modelo.Usuario;
import cl.alltogether.servicio.Servicio;
import cl.alltogether.vista.VentanaPrincipal;
import cl.alltogether.vista.VistaInicioUsuario;
import cl.alltogether.vista.VistaLogin;
import cl.alltogether.vista.VistaRegistro;

import java.util.Arrays;
import java.util.function.Consumer;

//gestion de las acciones relacionadas, registro, inicio de sesión y vinculación de usuarios.
public class ControladorUsuario {

    private final Servicio servicio;
    private final VentanaPrincipal ventana;

    private final VistaLogin vistaLogin;
    private final VistaRegistro vistaRegistro;
    private final VistaInicioUsuario vistaInicio;

    private final Consumer<Usuario> alIniciarSesion;
    private final Runnable irALogin;
    private final Runnable irARegistro;

    public ControladorUsuario(
            Servicio servicio,
            VentanaPrincipal ventana,
            VistaLogin vistaLogin,
            VistaRegistro vistaRegistro,
            VistaInicioUsuario vistaInicio,
            Consumer<Usuario> alIniciarSesion,
            Runnable irALogin,
            Runnable irARegistro
    ) {
        this.servicio = servicio;
        this.ventana = ventana;
        this.vistaLogin = vistaLogin;
        this.vistaRegistro = vistaRegistro;
        this.vistaInicio = vistaInicio;
        this.alIniciarSesion = alIniciarSesion;
        this.irALogin = irALogin;
        this.irARegistro = irARegistro;
    }

    //botones relacionados con usuarios
    public void configurarEventos() {

        // Inicio de sesión
        vistaLogin.getBotonIngresar().addActionListener(e -> {
            char[] clave = vistaLogin.getClave();

            try {
                Usuario usuario = servicio.entrar(
                        vistaLogin.getCorreo(),
                        clave
                );

                vistaLogin.limpiarCampos();
                alIniciarSesion.accept(usuario);

            } catch (Exception ex) {
                ventana.mostrarError(ex.getMessage());

            } finally {
                Arrays.fill(clave, '\0');
            }
        });

        vistaLogin.getBotonIrARegistro().addActionListener(e -> irARegistro.run());

        vistaLogin.getBotonVolver().addActionListener(e -> {
            vistaLogin.limpiarCampos();
            ventana.mostrarVista("BIENVENIDA");
        });

        // Registro de usuario
        vistaRegistro.getBotonCrearCuenta().addActionListener(e -> {

            char[] clave = vistaRegistro.getClave();
            char[] confirmar = vistaRegistro.getConfirmarClave();

            try {
                if (!Arrays.equals(clave, confirmar)) {
                    throw new IllegalArgumentException(
                            "Las contraseñas no coinciden."
                    );
                }

                Usuario usuario = servicio.registrar(
                        vistaRegistro.getNombre(),
                        vistaRegistro.getCorreo(),
                        clave,
                        vistaRegistro.getRolSeleccionado()
                );

                String mensaje = "Cuenta creada. "
                        + ("Cuidador".equals(usuario.rol)
                        ? "Tu código de vinculación es: " + usuario.codigoVinculacion
                        : "Ya puedes iniciar sesión.");

                ventana.mostrarMensaje(mensaje);

                vistaRegistro.limpiarCampos();
                irALogin.run();

            } catch (Exception ex) {
                ventana.mostrarError(ex.getMessage());

            } finally {
                Arrays.fill(clave, '\0');
                Arrays.fill(confirmar, '\0');
            }
        });

        vistaRegistro.getBotonVolver().addActionListener(e -> {
            vistaRegistro.limpiarCampos();
            ventana.mostrarVista("BIENVENIDA");
        });

        // Vinculación entre familiar y cuidador
        vistaInicio.getBotonVincular().addActionListener(e -> {

            String codigo = ventana.pedirEntrada(
                    "Introduce el código de 6 dígitos del cuidador:"
            );

            if (codigo == null) {
                return;
            }

            try {
                Usuario familiar = usuarioActual;

                if (familiar == null) {
                    throw new IllegalStateException(
                            "No hay un usuario con sesión iniciada."
                    );
                }

                servicio.vincular(familiar, codigo);
                ventana.mostrarMensaje("Cuidador vinculado.");

            } catch (Exception ex) {
                ventana.mostrarError(ex.getMessage());
            }
        });
    }

    private Usuario usuarioActual;

    //Actualiza el usuario
    public void establecerUsuarioActual(Usuario usuario) {
        this.usuarioActual = usuario;
    }
}