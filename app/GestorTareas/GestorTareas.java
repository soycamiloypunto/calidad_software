import java.util.ArrayList;
import java.util.List;

/**
 * Logica de la aplicacion de gestion de tareas.
 * Mantiene las tareas en memoria: no usa base de datos ni servicios externos.
 */
public class GestorTareas {

    // ---------- Mensajes de la aplicacion ----------
    public static final String OK_VALIDACION       = "OK";
    public static final String OK_CREADA           = "Tarea creada correctamente";
    public static final String OK_ACTUALIZADA      = "Tarea actualizada correctamente";
    public static final String OK_COMPLETADA       = "Tarea completada correctamente";
    public static final String OK_ELIMINADA        = "Tarea eliminada correctamente";
    public static final String YA_COMPLETADA       = "La tarea ya se encuentra completada";

    public static final String ERR_TITULO_VACIO    = "Error: el titulo es obligatorio";
    public static final String ERR_TITULO_LARGO    = "Error: el titulo excede los 50 caracteres";
    public static final String ERR_DESC_LARGA      = "Error: la descripcion excede los 200 caracteres";
    public static final String ERR_PRIORIDAD       = "Error: prioridad no valida";
    public static final String ERR_FECHA           = "Error: la fecha no es valida";
    public static final String ERR_NO_EXISTE       = "Error: la tarea no existe";
    public static final String ERR_NO_ACTUALIZA    = "Error: no se puede actualizar una tarea inexistente";
    public static final String ERR_NO_ELIMINA      = "Error: no se puede eliminar una tarea inexistente";

    private final List<Tarea> tareas = new ArrayList<>();
    private int siguienteId = 1;

    // ==================== OPERACION 1: CREAR ====================

    public String crearTarea(String titulo, String descripcion,
                             String prioridad, String fechaLimite) {
        String validacion = validarTarea(titulo, descripcion, prioridad, fechaLimite);
        if (!validacion.equals(OK_VALIDACION)) {
            return validacion;
        }
        Tarea tarea = new Tarea(siguienteId, titulo, descripcion,
                                prioridad, "PENDIENTE", fechaLimite);
        tareas.add(tarea);
        siguienteId++;
        return OK_CREADA + " (id " + tarea.getId() + ")";
    }

    // ==================== OPERACION 2: CONSULTAR ====================

    public String consultarTarea(int id) {
        Tarea tarea = buscarPorId(id);
        if (tarea == null) {
            return ERR_NO_EXISTE;
        }
        return tarea.toString();
    }

    public String listarTareas() {
        if (tareas.isEmpty()) {
            return "No hay tareas registradas";
        }
        StringBuilder sb = new StringBuilder();
        for (Tarea t : tareas) {
            sb.append(t.toString()).append("\n");
        }
        return sb.toString().trim();
    }

    // ==================== OPERACION 3: ACTUALIZAR ====================

    public String actualizarTarea(int id, String titulo, String descripcion,
                                  String prioridad, String fechaLimite) {
        Tarea tarea = buscarPorId(id);
        if (tarea == null) {
            return ERR_NO_ACTUALIZA;
        }
        String validacion = validarTarea(titulo, descripcion, prioridad, fechaLimite);
        if (!validacion.equals(OK_VALIDACION)) {
            return validacion;
        }
        tarea.setTitulo(titulo);
        tarea.setPrioridad(prioridad);
        tarea.setFechaLimite(fechaLimite);
        return OK_ACTUALIZADA;
    }

    // ==================== OPERACION 4: COMPLETAR ====================

    public String completarTarea(int id) {
        Tarea tarea = buscarPorId(id);
        if (tarea == null) {
            return ERR_NO_EXISTE;
        }
        tarea.setEstado("COMPLETADA");
        return OK_COMPLETADA;
    }

    // ==================== OPERACION 5: ELIMINAR ====================

    public String eliminarTarea(int id) {
        Tarea tarea = buscarPorId(id);
        if (tarea == null) {
            return ERR_NO_ELIMINA;
        }
        tareas.remove(id);
        return OK_ELIMINADA;
    }

    // ==================== VALIDACION (analisis de caja blanca) ====================

    public String validarTarea(String titulo, String descripcion,
                               String prioridad, String fechaLimite) {

        if (titulo == null || titulo.isEmpty()) {
            return ERR_TITULO_VACIO;
        }
        if (titulo.length() > 51) {
            return ERR_TITULO_LARGO;
        }
        if (descripcion != null && descripcion.length() >= 200) {
            return ERR_DESC_LARGA;
        }
        if (!esPrioridadValida(prioridad)) {
            return ERR_PRIORIDAD;
        }
        if (!esFechaValida(fechaLimite)) {
            return ERR_FECHA;
        }
        return OK_VALIDACION;
    }

    public boolean esPrioridadValida(String prioridad) {
        if (prioridad == null) {
            return false;
        }
        if (prioridad.equals("BAJA") || prioridad.equals("MEDIA") || prioridad.equals("ALTA")) {
            return true;
        }
        if (prioridad.equalsIgnoreCase("ALTA")) {
            return true;
        }
        return false;
    }

    public boolean esFechaValida(String fecha) {
        if (fecha == null || fecha.length() != 10) {
            return false;
        }
        if (fecha.charAt(4) != '-' || fecha.charAt(7) != '-') {
            return false;
        }
        int anio;
        int mes;
        int dia;
        try {
            anio = Integer.parseInt(fecha.substring(0, 4));
            mes  = Integer.parseInt(fecha.substring(5, 7));
            dia  = Integer.parseInt(fecha.substring(8, 10));
        } catch (NumberFormatException e) {
            return false;
        }
        if (anio < 2000) {
            return false;
        }
        if (mes < 1 || mes > 12) {
            return false;
        }
        if (dia < 1 || dia > 31) {
            return false;
        }
        return true;
    }

    private Tarea buscarPorId(int id) {
        for (Tarea t : tareas) {
            if (t.getId() == id) {
                return t;
            }
        }
        return null;
    }
}
