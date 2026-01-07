package App;
import java.util.Scanner;
import Structure.ManagerTask;
public class MainApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ManagerTask manager = new ManagerTask();
        int option;
        do {
            System.out.println("\n--- SISTEMA DE GESTIÓN DE TAREAS ---");
            System.out.println("1. Agregar tarea");
            System.out.println("2. Marcar tarea como completada");
            System.out.println("3. Eliminar tarea pendiente");
            System.out.println("4. Ver tareas pendientes");
            System.out.println("5. Ver próxima tarea");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");
            option = scanner.nextInt();
            scanner.nextLine(); // limpiar buffer
            switch (option) {
                case 1:
                    System.out.print("Ingrese la descripción de la tarea: ");
                    String description = scanner.nextLine();
                    manager.addTask(description);
                    break;
                case 2:
                    manager.completeTask();
                    break;
                case 3:
                    manager.deleteTask();
                    break;
                case 4:
                    manager.showPendingTasks();
                    break;
                case 5:
                    manager.showNextTask();
                    break;
                case 6:
                    System.out.println("Saliendo del sistema...");
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (option != 6);
        scanner.close();
    }
}

