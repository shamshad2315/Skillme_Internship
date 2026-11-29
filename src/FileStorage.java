import java.io.*;
import java.time.LocalDate;
import java.util.List;

public class FileStorage {
    private final String taskFile;
    private final String habitFile;

    public FileStorage(String taskFile, String habitFile) {
        this.taskFile = taskFile;
        this.habitFile = habitFile;
    }

    // Fields are separated by '|', so escape it (and backslash) inside text.
    private static String esc(String s) {
        return s.replace("\\", "\\\\").replace("|", "\\p");
    }
    private static String unesc(String s) {
        return s.replace("\\p", "|").replace("\\\\", "\\");
    }

    public void saveTasks(List<Task> tasks) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(taskFile))) {
            for (Task t : tasks) {
                w.write(t.getId() + "|" + esc(t.getTitle()) + "|" + esc(t.getCategory()) + "|"
                        + t.getPriority().name() + "|" + t.isCompleted());
                w.newLine();
            }
        } catch (IOException e) {
            System.out.println("Could not save tasks: " + e.getMessage());
        }
    }

    public void loadTasks(TaskList taskList) {
        File f = new File(taskFile);
        if (!f.exists()) return;
        try (BufferedReader r = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.isBlank()) continue;
                try {
                    String[] p = line.split("\\|", -1);
                    taskList.addLoaded(new Task(Integer.parseInt(p[0]), unesc(p[1]), unesc(p[2]),
                            Priority.valueOf(p[3]), Boolean.parseBoolean(p[4])));
                } catch (RuntimeException bad) {
                    System.out.println("Skipping corrupted task line: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read tasks file, starting empty. (" + e.getMessage() + ")");
        }
    }

    public void saveHabits(List<Habit> habits) {
        try (BufferedWriter w = new BufferedWriter(new FileWriter(habitFile))) {
            for (Habit h : habits) {
                w.write(esc(h.getName()) + "|" + h.getCurrentStreak() + "|" + h.getLongestStreak() + "|"
                        + (h.getLastCompletedDate() == null ? "none" : h.getLastCompletedDate().toString()));
                w.newLine();
            }
        } catch (IOException e) {
            System.out.println("Could not save habits: " + e.getMessage());
        }
    }

    public void loadHabits(HabitTracker tracker) {
        File f = new File(habitFile);
        if (!f.exists()) return;
        try (BufferedReader r = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = r.readLine()) != null) {
                if (line.isBlank()) continue;
                try {
                    String[] p = line.split("\\|", -1);
                    LocalDate last = p[3].equals("none") ? null : LocalDate.parse(p[3]);
                    tracker.addHabit(new Habit(unesc(p[0]), Integer.parseInt(p[1]),
                            Integer.parseInt(p[2]), last));
                } catch (RuntimeException bad) {
                    System.out.println("Skipping corrupted habit line: " + line);
                }
            }
        } catch (IOException e) {
            System.out.println("Could not read habits file, starting empty. (" + e.getMessage() + ")");
        }
    }
}