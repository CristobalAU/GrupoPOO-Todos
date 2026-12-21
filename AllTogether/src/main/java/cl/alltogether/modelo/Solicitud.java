package cl.alltogether.modelo;

public class Solicitud {
    private int id;
    private int familiarId;
    private Integer cuidadorId;
    private String tipo;
    private String descripcion;
    private String prioridad;
    private String estado;
    private String creada;
    private String actualizada;

    public Solicitud() {}

    public Solicitud(int id, int familiarId, Integer cuidadorId,
                     String tipo, String descripcion,
                     String prioridad, String fecha) {
        this.id = id;
        this.familiarId = familiarId;
        this.cuidadorId = cuidadorId;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.estado = "Pendiente";
        this.creada = fecha;
        this.actualizada = fecha;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getFamiliarId() { return familiarId; }
    public void setFamiliarId(int familiarId) { this.familiarId = familiarId; }

    public Integer getCuidadorId() { return cuidadorId; }
    public void setCuidadorId(Integer cuidadorId) { this.cuidadorId = cuidadorId; }

    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }

    public String getPrioridad() { return prioridad; }
    public void setPrioridad(String prioridad) { this.prioridad = prioridad; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getCreada() { return creada; }
    public void setCreada(String creada) { this.creada = creada; }

    public String getActualizada() { return actualizada; }
    public void setActualizada(String actualizada) { this.actualizada = actualizada; }
}
