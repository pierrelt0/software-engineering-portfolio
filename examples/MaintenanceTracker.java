import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/**
 * Supplemental Java practice example: laboratory equipment maintenance.
 * Uses fictional records and performs no external actions.
 * Run with Java 17+: java examples/MaintenanceTracker.java
 * Run checks: java examples/MaintenanceTracker.java --self-test
 */
public class MaintenanceTracker {
    enum Status { OVERDUE, DUE_TODAY, SCHEDULED, COMPLETED }

    static final class Task {
        private final String id;
        private final String equipment;
        private final LocalDate dueDate;
        private LocalDate completedOn;

        Task(String id, String equipment, LocalDate dueDate) {
            this.id = requireText(id, "ID");
            this.equipment = requireText(equipment, "Equipment");
            this.dueDate = Objects.requireNonNull(dueDate, "Due date");
        }

        String id() { return id; }
        String equipment() { return equipment; }
        LocalDate dueDate() { return dueDate; }

        Status statusOn(LocalDate date) {
            Objects.requireNonNull(date, "Report date");
            if (completedOn != null && !completedOn.isAfter(date)) {
                return Status.COMPLETED;
            }
            if (dueDate.isBefore(date)) return Status.OVERDUE;
            if (dueDate.equals(date)) return Status.DUE_TODAY;
            return Status.SCHEDULED;
        }

        void complete(LocalDate date) {
            Objects.requireNonNull(date, "Completion date");
            if (completedOn != null) {
                throw new IllegalStateException("Task already completed: " + id);
            }
            completedOn = date;
        }
    }

    static final class Tracker {
        private final Map<String, Task> tasks = new LinkedHashMap<>();

        void add(Task task) {
            Objects.requireNonNull(task, "Task");
            if (tasks.putIfAbsent(task.id(), task) != null) {
                throw new IllegalArgumentException("Duplicate ID: " + task.id());
            }
        }

        void complete(String id, LocalDate date) {
            Task task = tasks.get(id);
            if (task == null) {
                throw new IllegalArgumentException("Unknown task: " + id);
            }
            task.complete(date);
        }

        List<Task> dueOnOrBefore(LocalDate date) {
            Objects.requireNonNull(date, "Report date");
            List<Task> due = new ArrayList<>();
            for (Task task : tasks.values()) {
                Status status = task.statusOn(date);
                if (status == Status.OVERDUE || status == Status.DUE_TODAY) {
                    due.add(task);
                }
            }
            due.sort(Comparator.comparing(Task::dueDate).thenComparing(Task::id));
            return List.copyOf(due);
        }
    }

    private static String requireText(String value, String field) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException(field + " must not be blank");
        }
        return value.strip();
    }

    private static int checks;

    private static void check(boolean condition, String description) {
        if (!condition) throw new AssertionError(description);
        checks++;
    }

    private static void expectFailure(Class<? extends RuntimeException> type, Runnable action) {
        try {
            action.run();
            throw new AssertionError("Expected " + type.getSimpleName());
        } catch (RuntimeException error) {
            check(type.isInstance(error), "Wrong exception: " + error);
        }
    }

    private static void selfTest() {
        LocalDate today = LocalDate.of(2026, 12, 18);
        Tracker tracker = new Tracker();
        Task first = new Task("LAB-01", "Oscilloscope", today.minusDays(2));
        Task second = new Task("LAB-02", "Multimeter", today);
        Task later = new Task("LAB-03", "Power supply", today.plusDays(3));
        tracker.add(second);
        tracker.add(later);
        tracker.add(first);

        check(first.statusOn(today) == Status.OVERDUE, "Overdue status");
        check(second.statusOn(today) == Status.DUE_TODAY, "Due today status");
        check(later.statusOn(today) == Status.SCHEDULED, "Future status");
        check(tracker.dueOnOrBefore(today).equals(List.of(first, second)),
              "Due tasks ordered by date");
        tracker.complete(first.id(), today);
        check(first.statusOn(today) == Status.COMPLETED, "Completion status");
        check(first.statusOn(today.minusDays(1)) == Status.OVERDUE, "Historical report");
        check(tracker.dueOnOrBefore(today).equals(List.of(second)), "Exclude completed");
        expectFailure(IllegalArgumentException.class, () -> tracker.add(first));
        expectFailure(IllegalArgumentException.class, () -> tracker.complete("missing", today));
        expectFailure(IllegalStateException.class, () -> tracker.complete(first.id(), today));
        expectFailure(IllegalArgumentException.class, () -> new Task(" ", "Meter", today));
        expectFailure(NullPointerException.class, () -> new Task("X", "Meter", null));

        Task tie = new Task("LAB-00", "Signal generator", today);
        tracker.add(tie);
        check(tracker.dueOnOrBefore(today).equals(List.of(tie, second)), "ID tie-break");
        System.out.println(checks + " checks passed.");
    }

    private static void demo() {
        LocalDate reportDate = LocalDate.of(2026, 12, 18);
        Tracker tracker = new Tracker();
        tracker.add(new Task("LAB-01", "Oscilloscope", reportDate.minusDays(2)));
        tracker.add(new Task("LAB-02", "Multimeter", reportDate));
        tracker.add(new Task("LAB-03", "Power supply", reportDate.plusDays(3)));
        System.out.println("Maintenance queue for " + reportDate);
        for (Task task : tracker.dueOnOrBefore(reportDate)) {
            System.out.printf("%s | %s | %s | due %s%n",
                              task.id(), task.equipment(), task.statusOn(reportDate), task.dueDate());
        }
    }

    public static void main(String[] args) {
        if (args.length == 0) demo();
        else if (args.length == 1 && args[0].equals("--self-test")) selfTest();
        else throw new IllegalArgumentException("Usage: MaintenanceTracker [--self-test]");
    }
}
