package multithreading.custom.executor;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Random;
import java.util.UUID;

/**
 * Represents a unit of work submitted to {@link CustomExecutor}.
 * Tracks its own unique identifier and thread-safe {@link TaskStatus},
 * and simulates processing latency and occasional runtime failures.
 */
public class Task implements Runnable {
    private final UUID id;
    private final String taskName;
    private volatile TaskStatus status;
    private final Random random;

    /**
     * Creates a new task in the {@link TaskStatus#SUBMITTED} state.
     *
     * @param taskName human-readable name for logging and identification
     */
    public Task(String taskName) {
        this.id = UUID.randomUUID();
        this.taskName = taskName;
        this.status = TaskStatus.SUBMITTED;
        this.random = new Random();
    }

    /**
     * Simulates task execution (~200ms) and throws an {@link IllegalStateException}
     * with a 1-in-10 probability to exercise worker failure handling.
     */
    @Override
    public void run() {
        LocalDateTime startTime = LocalDateTime.now();

        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            // Preserve interrupt status for the caller/worker loop.
            Thread.currentThread().interrupt();
        }

        if (random.nextInt(10) == 0) {
            throw new IllegalStateException("Simulating Fail Task");
        }

        LocalDateTime endTime = LocalDateTime.now();

        long processingTime = ChronoUnit.MILLIS.between(startTime, endTime);
        System.out.println("Task " + this.taskName + " ended with processing time " + processingTime + "ms");
    }

    public void changeStatus(TaskStatus newStatus) {
        this.status = newStatus;
    }

    public UUID getId() {
        return id;
    }

    public String getTaskName() {
        return taskName;
    }

    public TaskStatus getStatus() {
        return status;
    }
}
