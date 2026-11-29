import java.time.LocalDate;

public class HabitTest {
    static int failed = 0;
    static void check(String name, boolean ok) {
        System.out.println((ok ? "PASS " : "FAIL ") + name);
        if (!ok) failed++;
    }
    public static void main(String[] a) {
        LocalDate d = LocalDate.of(2026, 1, 1);
        Habit h = new Habit("Read");
        h.markDone(d);
        check("first day streak = 1", h.getCurrentStreak() == 1);
        h.markDone(d.plusDays(1));
        h.markDone(d.plusDays(2));
        check("consecutive days -> 3", h.getCurrentStreak() == 3);
        check("same day twice ignored", h.markDone(d.plusDays(2)) == Habit.Result.ALREADY_DONE
                && h.getCurrentStreak() == 3);
        h.markDone(d.plusDays(5));
        check("missed days resets to 1", h.getCurrentStreak() == 1);
        check("longest streak kept (3)", h.getLongestStreak() == 3);
        System.exit(failed);
    }
}
