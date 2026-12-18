/**
 * Representa una tarea del gestor.
 * Aplicacion de apoyo para la ACA de Calidad de Software - CUN.
 */
public class Tarea {

    private int id;
    private String titulo;
    private String descripcion;
    private String prioridad;
    private String estado;
    private String fechaLimite;

    public Tarea(int id, String titulo, String descripcion,
                 String prioridad, String estado, String fechaLimite) {
        this.id = id;
        this.titulo = titulo;
        this.descripcion = descripcion;
        this.prioridad = prioridad;
        this.estado = estado;
        this.fechaLimite = fechaLimite;
    }

    public int getId()             { return id; }
    public String getTitulo()      { return titulo; }
    public String getDescripcion() { return descripcion; }
    public String getPrioridad()   { return prioridad; }
    public String getEstado()      { return estado; }
    public String getFechaLimite() { return fechaLimite; }

    public void setTitulo(String titulo)           { this.titulo = titulo; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public void setPrioridad(String prioridad)     { this.prioridad = prioridad; }
    public void setEstado(String estado)           { this.estado = estado; }
    public void setFechaLimite(String fechaLimite) { this.fechaLimite = fechaLimite; }

    @Override
    public String toString() {
        return "id: " + id
             + " | titulo: " + titulo
             + " | descripcion: " + descripcion
             + " | prioridad: " + prioridad
             + " | estado: " + estado
             + " | fechaLimite: " + fechaLimite;
    }
}
