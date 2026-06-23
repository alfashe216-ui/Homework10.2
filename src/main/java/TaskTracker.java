import java.util.ArrayList;
import java.util.List;

public class TaskTracker {
    private final List<Task> tasks;

    public TaskTracker() {
        this.tasks = new ArrayList<>();
    }

    public void addTask(String name) {
        tasks.add(new Task(name));
    }

    public void displayAllTasks() {
        for (Task task : tasks) {
            task.display();
        }
    }

    public void markTaskAsCompleted(String name) {
        for (Task task : tasks) {
            if (task.getName().equals(name)) {
                task.markAsCompleted();
                return;
            }
        }
        System.out.println("Задача с именем \"" + name + "\" не найдена");
    }

    public boolean getTaskStatus(String name) {
        for (Task task : tasks) {
            if (task.getName().equals(name)) {
                return task.getStatus();
            }
        }
        System.out.println("Задача с именем \"" + name + "\" не найдена");
        return false;
    }

    public void displayStatistics() {
        int total = tasks.size();
        int completed = 0;
        for (Task task : tasks) {
            if (task.getStatus()) {
                completed++;
            }
        }
        int open = total - completed;
        System.out.println("Всего задач: " + total);
        System.out.println("Выполнено: " + completed);
        System.out.println("Открыто: " + open);
    }
}