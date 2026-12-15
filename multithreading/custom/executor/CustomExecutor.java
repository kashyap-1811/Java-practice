package multithreading.custom.executor;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Coordinates a fixed-size pool of {@link Worker} threads and a bounded
 * {@link TaskQueue}
 * to execute {@link Task} instances concurrently.
 *
 * <p>
 * Supports immediate rejection when the queue is full, thread-safe execution
 * metrics
 * via {@link ExecutorStats}, and both graceful ({@link #close()}) and immediate
 * ({@link #closeNow()}) shutdown semantics.
 */
public class CustomExecutor {
    private static final int DEFAULT_WORKER_COUNT = 3;
    private static final int DEFAULT_QUEUE_CAPACITY = 5;
    /** Sentinel task enqueued during graceful shutdown to signal workers to exit. */
    private static final Task POISON_PILL = new Task("POISON-PILL");

    private final int workerCount;
    private final int queueSize;
    private final TaskQueue taskQueue;
    private final AtomicBoolean closed;
    private final List<Worker> workers;
    private final ExecutorStats executorStats;
    private final ReentrantLock lock;

    /**
     * Creates a {@code CustomExecutor} with default settings (3 workers, queue
     * capacity 5).
     */
    CustomExecutor() {
        this(DEFAULT_WORKER_COUNT, DEFAULT_QUEUE_CAPACITY);
    }

    /**
     * Creates a {@code CustomExecutor} with the specified worker count and queue
     * capacity.
     *
     * @param workerCount number of worker threads to start; must be positive
     * @param queueSize   maximum number of pending tasks in the queue; must be
     *                    positive
     * @throws IllegalArgumentException if {@code workerCount <= 0} or
     *                                  {@code queueSize <= 0}
     */
    CustomExecutor(int workerCount, int queueSize) {
        if (workerCount <= 0 || queueSize <= 0) {
            throw new IllegalArgumentException("Illegal value of workerCount or queueSize");
        }
        
        this.workerCount = workerCount;
        this.queueSize = queueSize;
        this.executorStats = new ExecutorStats();
        this.taskQueue = new TaskQueue(new ArrayBlockingQueue<>(queueSize), executorStats);
        this.closed = new AtomicBoolean(false);
        this.workers = new ArrayList<>();
        this.lock = new ReentrantLock();

        for (int i = 1; i <= workerCount; i++) {
            Worker worker = new Worker("Worker-" + i, taskQueue, executorStats);
            workers.add(worker);
            worker.start();
        }
    }

    /**
     * Submits a task to the bounded queue if the executor has not been closed.
     *
     * @param task the task to enqueue for execution
     * @return {@code true} if the task was accepted into the queue; {@code false}
     *         if rejected
     * @throws RejectedExecutionException if the executor has already been closed
     */
    public boolean submit(Task task) {
        // Synchronize submission with shutdown state to prevent tasks from being queued
        // after poison pills.
        lock.lock();

        try {
            if (closed.get()) {
                throw new RejectedExecutionException("Executor service is closed");
            }

            System.out.println(task.getTaskName() + " status: " + task.getStatus());
            executorStats.incrementActive();

            boolean taskResult = taskQueue.offer(task);
            executorStats.decrementActive();
            return taskResult;
        } finally {
            lock.unlock();
        }
    }

    /**
     * Initiates a graceful shutdown: rejects new submissions and enqueues one
     * {@code POISON-PILL} per worker so all pending tasks finish before workers
     * exit.
     * Subsequent calls have no effect.
     */
    public void close() {
        lock.lock();

        try {
            if (!closed.compareAndSet(false, true)) {
                return;
            }
            for (int i = 0; i < workerCount; i++) {
                taskQueue.put(POISON_PILL);
            }
        } finally {
            lock.unlock();
        }
    }

    /**
     * Attempts an immediate shutdown by interrupting all worker threads and marking
     * the executor as closed. Subsequent calls have no effect.
     */
    public void closeNow() {
        lock.lock();

        try {
            if (closed.get()) {
                return;
            }

            for (Worker worker : workers) {
                worker.stop();
            }
            closed.compareAndSet(false, true);
        } finally {
            lock.unlock();
        }
    }

    public String getStats() {
        return executorStats.toString();
    }

    /**
     * Blocks the calling thread until all worker threads have terminated.
     *
     * @throws InterruptedException if the current thread is interrupted while
     *                              waiting
     */
    public void awaitTermination() throws InterruptedException {
        for (Worker worker : workers) {
            worker.join();
        }
    }
}
