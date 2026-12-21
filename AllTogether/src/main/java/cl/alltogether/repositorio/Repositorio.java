
package cl.alltogether.repositorio;

import cl.alltogether.modelo.Evento;
import cl.alltogether.modelo.Solicitud;
import cl.alltogether.modelo.Usuario;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.reflect.TypeToken;

import java.io.Reader;
import java.io.Writer;
import java.io.IOException;
import java.lang.reflect.Type;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Repositorio {

    private final Gson gson = new GsonBuilder()
            .setPrettyPrinting()
            .create();

    private final Path carpeta;

    private final Type usuariosTipo =
            new TypeToken<ArrayList<Usuario>>() {}.getType();

    private final Type solicitudesTipo =
            new TypeToken<ArrayList<Solicitud>>() {}.getType();

    private final Type eventosTipo =
            new TypeToken<ArrayList<Evento>>() {}.getType();

    private final List<Usuario> usuarios;
    private final List<Solicitud> solicitudes;
    private final List<Evento> eventos;

    public Repositorio() {
        this(Paths.get("data"));
    }

    public Repositorio(Path carpeta) {
        this.carpeta = carpeta;

        try {
            Files.createDirectories(carpeta);
        } catch (IOException e) {
            throw new IllegalStateException(e);
        }

        usuarios = leer("usuarios.json", usuariosTipo);
        solicitudes = leer("solicitudes.json", solicitudesTipo);
        eventos = leer("historial.json", eventosTipo);
    }

    public List<Usuario> getUsuarios() {
        return Collections.unmodifiableList(usuarios);
    }

    public List<Solicitud> getSolicitudes() {
        return Collections.unmodifiableList(solicitudes);
    }

    public List<Evento> getEventos() {
        return Collections.unmodifiableList(eventos);
    }

    public void agregarUsuario(Usuario usuario) {
        usuarios.add(usuario);
    }

    public void agregarSolicitud(Solicitud solicitud) {
        solicitudes.add(solicitud);
    }

    public void agregarEvento(Evento evento) {
        eventos.add(evento);
    }

    private <T> List<T> leer(String nombre, Type tipo) {
        Path ruta = carpeta.resolve(nombre);

        if (!Files.exists(ruta)) {
            return new ArrayList<>();
        }

        try (Reader r = Files.newBufferedReader(
                ruta, StandardCharsets.UTF_8)) {

            List<T> resultado = gson.fromJson(r, tipo);

            return resultado == null
                    ? new ArrayList<>()
                    : resultado;

        } catch (Exception e) {
            throw new IllegalStateException(
                    "No se pudo leer " + ruta + ": " + e.getMessage(), e);
        }
    }

    private void escribir(String nombre, Object datos) {
        Path destino = carpeta.resolve(nombre);

        try {
            Path temporal = Files.createTempFile(
                    carpeta, "all-together-", ".tmp");

            try (Writer w = Files.newBufferedWriter(
                    temporal, StandardCharsets.UTF_8)) {
                gson.toJson(datos, w);
            }

            try {
                Files.move(
                        temporal,
                        destino,
                        StandardCopyOption.REPLACE_EXISTING,
                        StandardCopyOption.ATOMIC_MOVE
                );
            } catch (AtomicMoveNotSupportedException e) {
                Files.move(
                        temporal,
                        destino,
                        StandardCopyOption.REPLACE_EXISTING
                );
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Error al guardar " + nombre, e);
        }
    }

    public void guardarUsuarios() {
        escribir("usuarios.json", usuarios);
    }

    public void guardarSolicitudes() {
        escribir("solicitudes.json", solicitudes);
    }

    public void guardarEventos() {
        escribir("historial.json", eventos);
    }
}
