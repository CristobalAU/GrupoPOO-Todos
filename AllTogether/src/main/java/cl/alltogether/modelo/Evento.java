package cl.alltogether.modelo;

public class Evento {
    private int solicitudId;
    private int usuarioId;
    private String fecha;
    private String accion;

    public Evento() {} // Necesario para Gson

    public Evento(int solicitudId, int usuarioId, String fecha, String accion) {
        this.solicitudId = solicitudId;
        this.usuarioId = usuarioId;
        this.fecha = fecha;
        this.accion = accion;
    }

    public int getSolicitudId() { return solicitudId; }
    public void setSolicitudId(int solicitudId) { this.solicitudId = solicitudId; }

    public int getUsuarioId() { return usuarioId; }
    public void setUsuarioId(int usuarioId) { this.usuarioId = usuarioId; }

    public String getFecha() { return fecha; }
    public void setFecha(String fecha) { this.fecha = fecha; }

    public String getAccion() { return accion; }
    public void setAccion(String accion) { this.accion = accion; }
}
