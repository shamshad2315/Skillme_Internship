import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Habit {
    public enum Result { STARTED, CONTINUED, RESET, ALREADY_DONE }

    private final String name;
    private int currentStreak;
    private int longestStreak;
    private LocalDate lastCompletedDate;

    public Habit(String name) {
        this(name, 0, 0, null);
    }

    public Habit(String name, int currentStreak, int longestStreak, LocalDate lastCompletedDate) {
        this.name = name;
        this.currentStreak = currentStreak;
        this.longestStreak = Math.max(longestStreak, currentStreak);
        this.lastCompletedDate = lastCompletedDate;
    }

    public Result markDoneToday() {
        return markDone(LocalDate.now());
    }

    /** Same logic as markDoneToday, but with an explicit date so it can be tested. */
    public Result markDone(LocalDate today) {
        Result result;
        if (lastCompletedDate == null) {
            currentStreak = 1;
            result = Result.STARTED;
        } else {
            long gap = ChronoUnit.DAYS.between(lastCompletedDate, today);
            if (gap == 0) {
                return Result.ALREADY_DONE;
            } else if (gap == 1) {
                currentStreak++;
                result = Result.CONTINUED;
            } else {
                currentStreak = 1; // missed at least one day
                result = Result.RESET;
            }
        }
        lastCompletedDate = today;
        if (currentStreak > longestStreak) longestStreak = currentStreak;
        return result;
    }

    public String getName() { return name; }
    public int getCurrentStreak() { return currentStreak; }
    public int getLongestStreak() { return longestStreak; }
    public LocalDate getLastCompletedDate() { return lastCompletedDate; }

    @Override
    public String toString() {
        return String.format("%s - streak: %d (best: %d), last done: %s",
                name, currentStreak, longestStreak,
                lastCompletedDate == null ? "never" : lastCompletedDate.toString());
    }
}