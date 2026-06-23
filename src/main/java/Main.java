public class Main {
    public static void main() {
        TaskTracker tracker = new TaskTracker();

        tracker.addTask("Проверить авторизацию");
        tracker.addTask("Проверить регистрацию");
        tracker.addTask("Написать тесты");
        tracker.addTask("Создать документацию");

        System.out.println("Все задачи:");
        tracker.displayAllTasks();

        tracker.markTaskAsCompleted("Проверить авторизацию");
        tracker.markTaskAsCompleted("Написать тесты");

        System.out.println("\nПосле выполнения:");
        tracker.displayAllTasks();

        System.out.println("\nСтатус задачи 'Проверить регистрацию': " +
                (tracker.getTaskStatus("Проверить регистрацию") ? "Выполнена" : "Не выполнена"));

        System.out.println("\nСтатистика:");
        tracker.displayStatistics();
    }
}