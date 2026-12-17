package multithreading.custom.executor;

import java.util.concurrent.atomic.AtomicInteger;

/**
 * Thread-safe execution metrics for {@link CustomExecutor} backed by {@link AtomicInteger}
 * counters so multiple producer and worker threads can update stats concurrently without locks.
 */
public class ExecutorStats {
    private final AtomicInteger activeTasks = new AtomicInteger(0);
    private final AtomicInteger finishedTasks = new AtomicInteger(0);
    private final AtomicInteger failedTasks = new AtomicInteger(0);
    private final AtomicInteger rejectedTasks = new AtomicInteger(0);
    private final AtomicInteger totalSubmittedTask = new AtomicInteger(0);

    public void incrementActive() {
        totalSubmittedTask.incrementAndGet();
        activeTasks.incrementAndGet();
    }

    public void decrementActive() {
        activeTasks.decrementAndGet();
    }

    public void incrementFinished() {
        finishedTasks.incrementAndGet();
        decrementActive();
    }

    public void incrementFailed() {
        failedTasks.incrementAndGet();
        decrementActive();
    }

    public void incrementRejected() {
        rejectedTasks.incrementAndGet();
        decrementActive();
    }

    @Override
    public String toString() {
        return "Finished Tasks: " + finishedTasks + "\n" +
                "Failed Tasks: " + failedTasks + "\n" +
                "Rejected Tasks: " + rejectedTasks + "\n" +
                "Total Submitted: " + totalSubmittedTask;
    }
}
