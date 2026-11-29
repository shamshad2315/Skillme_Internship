import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        TaskList taskList = new TaskList();
        HabitTracker habitTracker = new HabitTracker();
        FileStorage storage = new FileStorage("tasks.txt", "habits.txt");
        Scanner scanner = new Scanner(System.in);

        // Load saved data (missing/corrupted files just start empty)
        storage.loadTasks(taskList);
        storage.loadHabits(habitTracker);
        System.out.println("Loaded " + taskList.getTasks().size() + " task(s) and "
                + habitTracker.getHabits().size() + " habit(s).");

        boolean running = true;

        while (running) {
            System.out.println("\n===== TaskForge =====");
            System.out.println("1) Add task");
            System.out.println("2) List tasks");
            System.out.println("3) Complete task");
            System.out.println("4) Filter tasks (by category / priority)");
            System.out.println("5) Add habit");
            System.out.println("6) List habits");
            System.out.println("7) Mark habit done today");
            System.out.println("8) Save & Exit");
            System.out.print("Choose an option: ");

            // hasNextLine check: Ctrl+D / end of input behaves like Exit
            String choice = scanner.hasNextLine() ? scanner.nextLine().trim() : "8";

            switch (choice) {
                case "1":
                    System.out.print("Title: ");
                    String title = scanner.nextLine().trim();
                    if (title.isEmpty()) {
                        System.out.println("Error: title cannot be empty.");
                        break;
                    }
                    System.out.print("Category (e.g. Work, Study, Home): ");
                    String category = scanner.nextLine().trim();
                    if (category.isEmpty()) {
                        category = "General";
                    }
                    System.out.print("Priority (HIGH/MEDIUM/LOW): ");
                    Priority priority = parsePriority(scanner.nextLine());
                    if (priority == null) {
                        System.out.println("Invalid priority, using MEDIUM.");
                        priority = Priority.MEDIUM;
                    }
                    Task t = taskList.addTask(title, category, priority);
                    System.out.println("Task added with id " + t.getId() + ".");
                    break;

                case "2":
                    taskList.listTasks();
                    break;

                case "3":
                    taskList.listTasks();
                    System.out.print("Enter the task NUMBER (the digit after #) to complete: ");
                    String input = scanner.nextLine().trim();
                    try {
                        int id = Integer.parseInt(input);
                        int result = taskList.completeTask(id);
                        if (result == 0) {
                            System.out.println("Task " + id + " marked as done. ✔");
                        } else if (result == 1) {
                            System.out.println("Error: no task found with id " + id + ".");
                        } else {
                            System.out.println("Task " + id + " is already completed.");
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: '" + input + "' is not a number. Type the id, for example: 1");
                    }
                    break;

                case "4":
                    System.out.print("Filter by (1) category or (2) priority: ");
                    String mode = scanner.nextLine().trim();
                    if (mode.equals("1")) {
                        System.out.print("Category: ");
                        taskList.printTasks(taskList.filterByCategory(scanner.nextLine().trim()));
                    } else if (mode.equals("2")) {
                        System.out.print("Priority (HIGH/MEDIUM/LOW): ");
                        Priority p = parsePriority(scanner.nextLine());
                        if (p == null) {
                            System.out.println("Error: invalid priority.");
                        } else {
                            taskList.printTasks(taskList.filterByPriority(p));
                        }
                    } else {
                        System.out.println("Invalid choice. Type 1 or 2.");
                    }
                    break;

                case "5":
                    System.out.print("Habit name: ");
                    String habitName = scanner.nextLine().trim();
                    if (habitName.isEmpty()) {
                        System.out.println("Error: habit name cannot be empty.");
                        break;
                    }
                    habitTracker.addHabit(new Habit(habitName));
                    System.out.println("Habit added.");
                    break;

                case "6":
                    printHabits(habitTracker);
                    break;

                case "7":
                    printHabits(habitTracker);
                    if (habitTracker.getHabits().isEmpty()) break;
                    System.out.print("Enter the habit NUMBER to mark done today: ");
                    String habitInput = scanner.nextLine().trim();
                    try {
                        int n = Integer.parseInt(habitInput);
                        Habit h = habitTracker.find(n - 1);
                        if (h == null) {
                            System.out.println("Error: no habit with number " + n + ".");
                            break;
                        }
                        switch (h.markDoneToday()) {
                            case STARTED:
                                System.out.println("Streak started! Day 1. 🔥");
                                break;
                            case CONTINUED:
                                System.out.println("Nice! Streak is now " + h.getCurrentStreak() + ". 🔥");
                                break;
                            case RESET:
                                System.out.println("You missed a day, streak reset to 1.");
                                break;
                            case ALREADY_DONE:
                                System.out.println("Already marked done today.");
                                break;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Error: '" + habitInput + "' is not a number.");
                    }
                    break;

                case "8":
                    storage.saveTasks(taskList.getTasks());
                    storage.saveHabits(habitTracker.getHabits());
                    System.out.println("Data saved. Goodbye!");
                    running = false;
                    break;

                default:
                    System.out.println("Invalid option. Please choose 1-8.");
            }
        }
        scanner.close();
    }

    // Returns null if the text is not HIGH / MEDIUM / LOW
    private static Priority parsePriority(String text) {
        try {
            return Priority.valueOf(text.trim().toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }

    private static void printHabits(HabitTracker tracker) {
        if (tracker.getHabits().isEmpty()) {
            System.out.println("No habits yet.");
            return;
        }
        int i = 1;
        for (Habit h : tracker.getHabits()) {
            System.out.println(i++ + ". " + h);
        }
    }
}