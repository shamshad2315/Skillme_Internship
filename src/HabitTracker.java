import java.util.ArrayList;
import java.util.List;

public class HabitTracker {
    private final List<Habit> habits = new ArrayList<>();

    public List<Habit> getHabits() { return habits; }

    public void addHabit(Habit habit) { habits.add(habit); }

    public Habit find(int index) {
        return (index >= 0 && index < habits.size()) ? habits.get(index) : null;
    }
}