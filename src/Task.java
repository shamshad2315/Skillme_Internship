public class Task {
    private final int id;
    private final String title;
    private final String category;
    private final Priority priority;   // HIGH, MEDIUM or LOW
    private boolean completed;

    public Task(int id, String title, String category, Priority priority) {
        this(id, title, category, priority, false);
    }

    // Used when loading from file (task may already be completed)
    public Task(int id, String title, String category, Priority priority, boolean completed) {
        this.id = id;
        this.title = title;
        this.category = category;
        this.priority = priority;
        this.completed = completed;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getCategory() { return category; }
    public Priority getPriority() { return priority; }
    public boolean isCompleted() { return completed; }
    public void markCompleted() { this.completed = true; }

    @Override
    public String toString() {
        String status = completed ? "[DONE]" : "[    ]";
        return status + " #" + id + " " + title
                + " (Category: " + category + ", Priority: " + priority + ")";
    }
}
