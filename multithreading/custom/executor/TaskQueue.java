package multithreading.custom.executor;

import java.util.concurrent.BlockingQueue;

/**
 * Bounded thread-safe queue wrapper around a {@link BlockingQueue} for storing pending
 * {@link Task} instances and updating task lifecycle statuses on enqueue/rejection.
 */
public class TaskQueue {
    private final int queueSize;
    private final BlockingQueue<Task> queue;
    private final ExecutorStats executorStats;

    /**
     * Wraps the given blocking queue and records its initial capacity.
     *
     * @param queue         backing {@link BlockingQueue} (expected to be empty on construction)
     * @param executorStats shared statistics collector used to record rejected tasks
     */
    public TaskQueue(BlockingQueue<Task> queue, ExecutorStats executorStats) {
        this.queueSize = queue.remainingCapacity();
        this.queue = queue;
        this.executorStats = executorStats;
    }

    /**
     * Attempts to enqueue the task without blocking.
     *
     * <p>Sets status to {@link TaskStatus#QUEUED} prior to insertion to avoid racing
     * with a worker thread picking up the task before status is updated. If the queue
     * is full, marks the task {@link TaskStatus#REJECTED} and increments rejection stats.
     *
     * @param task the task to enqueue
     * @return {@code true} if accepted into the queue; {@code false} if the queue is full
     */
    public boolean offer(Task task) {
        task.changeStatus(TaskStatus.QUEUED);
        if (queue.offer(task)) {
            return true;
        }

        task.changeStatus(TaskStatus.REJECTED);
        executorStats.incrementRejected();
        return false;
    }

    /**
     * Inserts the task into the queue, waiting if necessary for space to become available.
     * Preserves the thread's interrupt status if interrupted while waiting.
     *
     * @param task the task to insert
     * @return {@code true} once the task has been inserted
     */
    public boolean put(Task task) {
        boolean interrupted = false;
        try {
            while (true) {
                try {
                    queue.put(task);
                    return true;
                } catch (InterruptedException e) {
                    interrupted = true;
                }
            }
        } finally {
            if (interrupted) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /**
     * Retrieves and removes the head task, waiting if necessary until one is available.
     *
     * @return the next {@link Task} to execute
     * @throws InterruptedException if interrupted while waiting
     */
    public Task take() throws InterruptedException {
        return queue.take();
    }

    public int size() {
        return queue.size();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public boolean isFull() {
        return queueSize == queue.size();
    }

    public int getCapacity() {
        return queueSize;
    }
}
