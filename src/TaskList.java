import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TaskList {
    private final List<Task> tasks = new ArrayList<>();
    private int nextId = 1;

    public Task addTask(String title, String category, Priority priority) {
        Task task = new Task(nextId++, title, category, priority);
        tasks.add(task);
        return task;
    }

    public void addLoaded(Task task) {
        tasks.add(task);
        nextId = Math.max(nextId, task.getId() + 1);
    }

    public List<Task> getTasks() {
        return tasks;
    }

    public void listTasks() {
        printTasks(tasks);
    }

    public void printTasks(List<Task> taskSubset) {
        if (taskSubset.isEmpty()) {
            System.out.println("No tasks found.");
            return;
        }
        for (Task task : taskSubset) {
            System.out.println(task);
        }
    }

    public int completeTask(int id) {
        for (Task task : tasks) {
            if (task.getId() == id) {
                if (task.isCompleted()) {
                    return 2;
                }
                task.markCompleted();
                return 0;
            }
        }
        return 1;
    }

    public List<Task> filterByCategory(String category) {
        return tasks.stream()
                .filter(task -> task.getCategory().equalsIgnoreCase(category))
                .collect(Collectors.toList());
    }

    public List<Task> filterByPriority(Priority priority) {
        return tasks.stream()
                .filter(task -> task.getPriority() == priority)
                .collect(Collectors.toList());
    }
}
