public class Task {
    private final String name;
    private boolean isCompleted;

    public Task(String name) {
        this.name = name;
        this.isCompleted = false;
    }

    public void markAsCompleted() {
        this.isCompleted = true;
    }

    public boolean getStatus() {
        return isCompleted;
    }

    public String getName() {
        return name;
    }

    public void display() {
        String checkbox = isCompleted ? "[x]" : "[ ]";
        System.out.println(checkbox + " " + name);
    }
}