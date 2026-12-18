import java.util.Scanner;

/**
 * Menu de consola de la aplicacion de gestion de tareas.
 * Ejecutar con:  javac *.java   y luego   java App
 */
public class App {

    private static final GestorTareas gestor = new GestorTareas();
    private static final Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            String opcion = sc.nextLine().trim();
            try {
                switch (opcion) {
                    case "1": crear();      break;
                    case "2": consultar();  break;
                    case "3": listar();     break;
                    case "4": actualizar(); break;
                    case "5": completar();  break;
                    case "6": eliminar();   break;
                    case "0": salir = true; break;
                    default:  System.out.println(">> Opcion no valida");
                }
            } catch (Exception e) {
                System.out.println(">> Error inesperado: " + e);
            }
        }
        System.out.println("Fin del programa.");
    }

    private static void mostrarMenu() {
        System.out.println();
        System.out.println("========= GESTOR DE TAREAS =========");
        System.out.println(" 1. Crear tarea");
        System.out.println(" 2. Consultar tarea por id");
        System.out.println(" 3. Listar todas las tareas");
        System.out.println(" 4. Actualizar tarea");
        System.out.println(" 5. Completar tarea");
        System.out.println(" 6. Eliminar tarea");
        System.out.println(" 0. Salir");
        System.out.print("Opcion: ");
    }

    private static void crear() {
        System.out.print("Titulo: ");
        String titulo = sc.nextLine();
        System.out.print("Descripcion (opcional): ");
        String descripcion = sc.nextLine();
        System.out.print("Prioridad (BAJA / MEDIA / ALTA): ");
        String prioridad = sc.nextLine();
        System.out.print("Fecha limite (AAAA-MM-DD): ");
        String fecha = sc.nextLine();
        System.out.println(">> " + gestor.crearTarea(titulo, descripcion, prioridad, fecha));
    }

    private static void consultar() {
        System.out.print("Id de la tarea: ");
        int id = leerEntero();
        System.out.println(">> " + gestor.consultarTarea(id));
    }

    private static void listar() {
        System.out.println(">> Tareas registradas:");
        System.out.println(gestor.listarTareas());
    }

    private static void actualizar() {
        System.out.print("Id de la tarea: ");
        int id = leerEntero();
        System.out.print("Nuevo titulo: ");
        String titulo = sc.nextLine();
        System.out.print("Nueva descripcion: ");
        String descripcion = sc.nextLine();
        System.out.print("Nueva prioridad: ");
        String prioridad = sc.nextLine();
        System.out.print("Nueva fecha limite: ");
        String fecha = sc.nextLine();
        System.out.println(">> " + gestor.actualizarTarea(id, titulo, descripcion, prioridad, fecha));
    }

    private static void completar() {
        System.out.print("Id de la tarea: ");
        int id = leerEntero();
        System.out.println(">> " + gestor.completarTarea(id));
    }

    private static void eliminar() {
        System.out.print("Id de la tarea: ");
        int id = leerEntero();
        System.out.println(">> " + gestor.eliminarTarea(id));
    }

    private static int leerEntero() {
        String texto = sc.nextLine().trim();
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            System.out.println(">> El id debe ser un numero entero. Se usara -1.");
            return -1;
        }
    }
}
