import java.util.ArrayList;

public class TaskManager {

    private ArrayList<Task> tasks = new ArrayList<>();

    // CREATE
    public void addTask(Task task) {
        tasks.add(task);
        System.out.println("Task added successfully.");
    }

    // READ
    public void viewAllTasks() {
        if (tasks.isEmpty()) {
            System.out.println("No tasks available.");
            return;
        }

        for (Task task : tasks) {
            System.out.println(task);
        }
    }

    // UPDATE
    public void updateTask(int taskId, String newTitle) {
        for (Task task : tasks) {
            if (task.getId() == taskId) {
                task.setTitle(newTitle);
                System.out.println("Task updated successfully.");
                return;
            }
        }

        System.out.println("Task not found.");
    }

    // DELETE
    public void deleteTask(int taskId) {
        for (Task task : tasks) {
            if (task.getId() == taskId) {
                tasks.remove(task);
                System.out.println("Task deleted successfully.");
                return;
            }
        }

        System.out.println("Task not found.");
    }
}