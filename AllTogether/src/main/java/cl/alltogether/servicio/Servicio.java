
package cl.alltogether.servicio;

import cl.alltogether.modelo.Evento;
import cl.alltogether.modelo.Solicitud;
import cl.alltogether.modelo.Usuario;
import cl.alltogether.repositorio.Repositorio;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.SecureRandom;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class Servicio {

    private final Repositorio repo;
    private final SecureRandom random = new SecureRandom();

    private final DateTimeFormatter formato =
            DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm");

    public Servicio(Repositorio repo) {
        this.repo = repo;
    }

    private String ahora() {
        return LocalDateTime.now().format(formato);
    }

    private String hash(char[] clave, byte[] sal) {
        PBEKeySpec spec = new PBEKeySpec(clave, sal, 210_000, 256);

        try {
            byte[] h = SecretKeyFactory
                    .getInstance("PBKDF2WithHmacSHA256")
                    .generateSecret(spec)
                    .getEncoded();

            return Base64.getEncoder().encodeToString(h);

        } catch (Exception e) {
            throw new IllegalStateException(e);

        } finally {
            spec.clearPassword();
        }
    }

    public Usuario registrar(
            String nombre,
            String correo,
            char[] clave,
            String rol) {

        nombre = nombre.trim();
        correo = correo.trim().toLowerCase(Locale.ROOT);

        if (nombre.isBlank()
                || !correo.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            throw new IllegalArgumentException(
                    "Ingresa nombre y correo válidos.");
        }

        if (clave.length < 8) {
            throw new IllegalArgumentException(
                    "La contraseña debe tener al menos 8 caracteres.");
        }

        if (!rol.equals("Familiar") && !rol.equals("Cuidador")) {
            throw new IllegalArgumentException("Rol inválido.");
        }

        for (Usuario u : repo.getUsuarios()) {
            if (u.getCorreo().equalsIgnoreCase(correo)) {
                throw new IllegalArgumentException(
                        "Ese correo ya está registrado.");
            }
        }

        byte[] sal = new byte[16];
        random.nextBytes(sal);

        int id = repo.getUsuarios().stream()
                .mapToInt(Usuario::getId)
                .max()
                .orElse(0) + 1;

        String codigo = rol.equals("Cuidador")
                ? String.format("%06d", random.nextInt(1_000_000))
                : null;

        Usuario u = new Usuario(
                id,
                nombre,
                correo,
                hash(clave, sal),
                Base64.getEncoder().encodeToString(sal),
                rol,
                codigo
        );

        repo.agregarUsuario(u);
        repo.guardarUsuarios();

        return u;
    }

    public Usuario entrar(String correo, char[] clave) {

        for (Usuario u : repo.getUsuarios()) {
            if (u.getCorreo().equalsIgnoreCase(correo.trim())) {

                byte[] sal = Base64.getDecoder()
                        .decode(u.getSal());

                String calculado = hash(clave, sal);

                if (java.security.MessageDigest.isEqual(
                        calculado.getBytes(
                                java.nio.charset.StandardCharsets.UTF_8),
                        u.getClaveHash().getBytes(
                                java.nio.charset.StandardCharsets.UTF_8))) {
                    return u;
                }
            }
        }

        throw new IllegalArgumentException(
                "Correo o contraseña incorrectos.");
    }

    public void vincular(Usuario familiar, String codigo) {

        if (!familiar.getRol().equals("Familiar")) {
            throw new IllegalArgumentException(
                    "Solo un familiar puede vincularse.");
        }

        Usuario cuidador = repo.getUsuarios().stream()
                .filter(u -> u.getRol().equals("Cuidador")
                        && u.getCodigoVinculacion() != null
                        && u.getCodigoVinculacion()
                        .equals(codigo.trim()))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "Código no encontrado."));

        familiar.setCuidadorId(cuidador.getId());

        repo.guardarUsuarios();
    }

    public Solicitud crear(
            Usuario familiar,
            String tipo,
            String descripcion,
            String prioridad) {

        if (!familiar.getRol().equals("Familiar")) {
            throw new IllegalArgumentException(
                    "Solo familiares crean solicitudes.");
        }

        if (familiar.getCuidadorId() == null) {
            throw new IllegalArgumentException(
                    "Primero vincula un cuidador.");
        }

        if (descripcion.trim().isBlank()) {
            throw new IllegalArgumentException(
                    "Escribe una descripción.");
        }

        int id = repo.getSolicitudes().stream()
                .mapToInt(Solicitud::getId)
                .max()
                .orElse(0) + 1;

        Solicitud s = new Solicitud(
                id,
                familiar.getId(),
                familiar.getCuidadorId(),
                tipo,
                descripcion.trim(),
                prioridad,
                ahora()
        );

        repo.agregarSolicitud(s);
        repo.guardarSolicitudes();

        repo.agregarEvento(new Evento(
                s.getId(),
                familiar.getId(),
                ahora(),
                "Solicitud creada"
        ));

        repo.guardarEventos();

        return s;
    }

    public List<Solicitud> visibles(Usuario usuario) {

        List<Solicitud> lista = new ArrayList<>();

        for (Solicitud s : repo.getSolicitudes()) {
            if (usuario.getRol().equals("Familiar")
                    ? s.getFamiliarId() == usuario.getId()
                    : Objects.equals(
                    s.getCuidadorId(), usuario.getId())) {
                lista.add(s);
            }
        }

        lista.sort(
                Comparator.comparingInt(Solicitud::getId).reversed());

        return lista;
    }

    public void cambiarEstado(
            Usuario cuidador,
            Solicitud s,
            String nuevo) {

        if (!cuidador.getRol().equals("Cuidador")
                || !Objects.equals(
                s.getCuidadorId(), cuidador.getId())) {
            throw new IllegalArgumentException("Sin permiso.");
        }

        if (!((s.getEstado().equals("Pendiente")
                && nuevo.equals("Recibida"))
                || (s.getEstado().equals("Recibida")
                && nuevo.equals("Atendida")))) {

            throw new IllegalArgumentException(
                    "Transición inválida: primero recibir y luego atender.");
        }

        s.setEstado(nuevo);
        s.setActualizada(ahora());

        repo.guardarSolicitudes();

        repo.agregarEvento(new Evento(
                s.getId(),
                cuidador.getId(),
                ahora(),
                "Estado actualizado: " + nuevo
        ));

        repo.guardarEventos();
    }

    public List<Evento> historial(
            Usuario usuario,
            Solicitud s) {

        if (!visibles(usuario).contains(s)) {
            throw new IllegalArgumentException("Sin permiso.");
        }

        List<Evento> lista = new ArrayList<>();

        for (Evento e : repo.getEventos()) {
            if (e.getSolicitudId() == s.getId()) {
                lista.add(e);
            }
        }

        return lista;
    }
}
