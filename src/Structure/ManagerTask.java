package Structure;

import java.util.Stack;
import java.util.Queue;
import java.util.LinkedList;

public class ManagerTask {

    private Stack<Task> pendingTasks;
    private Queue<Task> completedTasks;

    public ManagerTask() {
        pendingTasks = new Stack<>();
        completedTasks = new LinkedList<>();
    }

    // 1. Agregar tarea
    public void addTask(String description) {
        pendingTasks.push(new Task(description));
        System.out.println("Tarea agregada correctamente.");
    }

    // 2. Marcar tarea como completada
    public void completeTask() {
        if (pendingTasks.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
        } else {
            Task task = pendingTasks.pop();
            completedTasks.add(task);
            System.out.println("Tarea completada: " + task);
        }
    }

    // 3. Eliminar tarea pendiente
    public void deleteTask() {
        if (pendingTasks.isEmpty()) {
            System.out.println("No hay tareas para eliminar.");
        } else {
            Task task = pendingTasks.pop();
            System.out.println("Tarea eliminada: " + task);
        }
    }

    // 4. Ver tareas pendientes
    public void showPendingTasks() {
        if (pendingTasks.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
        } else {
            System.out.println("Tareas pendientes:");
            for (int i = pendingTasks.size() - 1; i >= 0; i--) {
                System.out.println("- " + pendingTasks.get(i));
            }
        }
    }

    // 5. Ver próxima tarea
    public void showNextTask() {
        if (pendingTasks.isEmpty()) {
            System.out.println("No hay tareas pendientes.");
        } else {
            System.out.println("Próxima tarea: " + pendingTasks.peek());
        }
    }
}
