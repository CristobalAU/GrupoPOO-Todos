package cl.alltogether.modelo;

public class Usuario {
    private int id;
    private String nombre;
    private String correo;
    private String claveHash;
    private String sal;
    private String rol;
    private String codigoVinculacion;
    private Integer cuidadorId;

    public Usuario() {} // Necesario para Gson

    public Usuario(int id, String nombre, String correo, String hash,
                   String sal, String rol, String codigo) {
        this.id = id;
        this.nombre = nombre;
        this.correo = correo;
        this.claveHash = hash;
        this.sal = sal;
        this.rol = rol;
        this.codigoVinculacion = codigo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getClaveHash() {
        return claveHash;
    }

    public void setClaveHash(String claveHash) {
        this.claveHash = claveHash;
    }

    public String getSal() {
        return sal;
    }

    public void setSal(String sal) {
        this.sal = sal;
    }

    public String getRol() {
        return rol;
    }

    public void setRol(String rol) {
        this.rol = rol;
    }

    public String getCodigoVinculacion() {
        return codigoVinculacion;
    }

    public void setCodigoVinculacion(String codigoVinculacion) {
        this.codigoVinculacion = codigoVinculacion;
    }

    public Integer getCuidadorId() {
        return cuidadorId;
    }

    public void setCuidadorId(Integer cuidadorId) {
        this.cuidadorId = cuidadorId;
    }

    @Override
    public String toString() {
        return nombre + " (" + correo + ")";
    }
}
